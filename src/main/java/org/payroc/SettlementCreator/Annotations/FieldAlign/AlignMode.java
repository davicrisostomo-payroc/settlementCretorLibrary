package org.payroc.SettlementCreator.Annotations.FieldAlign;

import org.apache.commons.lang3.StringUtils;

public enum AlignMode {
    LEFT,
    RIGHT;

    public String getAlignedString(String value, int size, char padChar){
        return this == LEFT ? StringUtils.leftPad(value, size, padChar) :
        StringUtils.rightPad(value, size, padChar);
    }
    public AlignMode getLeft(){
        return LEFT;
    }
    public AlignMode getRight(){
        return RIGHT;
    }
}
