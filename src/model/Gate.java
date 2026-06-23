package model;

import enums.GateType;

public class Gate {
    private int gateNumber;
    private GateType gateType;

    public Gate(int gateNumber, GateType gateType){
        this.gateNumber = gateNumber;
        this.gateType = gateType;
    }

    public int getGateNumber() {
        return gateNumber;
    }

    public GateType getGateType() {
        return gateType;
    }
}
