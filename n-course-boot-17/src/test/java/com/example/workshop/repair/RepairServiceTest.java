package com.example.workshop.repair;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.workshop.ShopSettings;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import java.time.LocalTime;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class RepairServiceTest {

    private final RepairRepository repairs = mock();
    private final ShopSettings settings =
            new ShopSettings("Test", LocalTime.of(9, 0), LocalTime.of(18, 0), 2);
    private final RepairService service = new RepairService(repairs, settings, new SimpleMeterRegistry());

    @Test
    void refusesABikeWhenTheWorkshopIsFull() {
        when(repairs.countByStateNot(RepairState.COLLECTED)).thenReturn(2L);

        assertThatThrownBy(() -> service.receive(
                new NewRepair("Cargo bike", "Flat tyre", "Ann Miller", "555 0101")))
                .isInstanceOf(WorkshopFullException.class);

        verify(repairs, never()).save(any());
    }

    @Test
    void namesTheNumberThatIsMissing() {
        when(repairs.findWithLinesById(9)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(9)).hasMessageContaining("9");
    }

    @Test
    void countsOnlyOpenRepairs() {
        when(repairs.countByStateNot(RepairState.COLLECTED)).thenReturn(1L);

        assertThat(service.open()).isEqualTo(1);
    }
}
