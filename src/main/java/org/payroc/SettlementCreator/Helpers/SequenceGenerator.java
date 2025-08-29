package org.payroc.SettlementCreator.Helpers;

import java.util.concurrent.atomic.AtomicInteger;
/**

 * @author alexey 8/20/13 2:47 PM

 */
public class SequenceGenerator {
    private static final ThreadLocal<AtomicInteger> sequenceNumber = new ThreadLocal<AtomicInteger>() {
        @Override
        protected AtomicInteger initialValue() {
            return new AtomicInteger(1);
        }
    };
    public static int getNextSequenceNumber() {
        return sequenceNumber.get().getAndIncrement();
    }
    public static void reset() {
        sequenceNumber.remove();
    }
}

