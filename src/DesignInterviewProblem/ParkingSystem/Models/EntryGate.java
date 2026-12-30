package DesignInterviewProblem.ParkingSystem.Models;

import DesignInterviewProblem.ParkingSystem.Enums.GateType;

public class EntryGate extends Gate{

    public EntryGate(String id) {
        super(id);
    }

    @Override
    public GateType getType() {
        return GateType.ENTRY;
    }

}
