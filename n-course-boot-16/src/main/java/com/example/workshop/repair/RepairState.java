package com.example.workshop.repair;

public enum RepairState {
    RECEIVED, IN_WORK, READY, COLLECTED;

    boolean canBecome(RepairState next) {
        return switch (this) {
            case RECEIVED -> next == IN_WORK;
            case IN_WORK -> next == READY;
            case READY -> next == IN_WORK || next == COLLECTED;
            case COLLECTED -> false;
        };
    }
}
