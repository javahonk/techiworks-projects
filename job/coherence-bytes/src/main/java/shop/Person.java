package shop;

import java.io.Serializable;
import java.time.LocalDate;

public record Person(String name, LocalDate born, String zip) implements Serializable {
}
