package org.payroc.SettlementCreator.TSYS.D256.Models;

public class D256FileSummary {
    public long totalBatchDebitAmount;
    public long totalBatchCreditAmount;
    public int numberOfDebits;
    public int numberOfCredits;

    public BatchTrailer createBatchTrailer(int sequenceNumber)
    {
        BatchTrailer batchTrailer = new BatchTrailer();
        batchTrailer.setSequenceNumber(sequenceNumber);
        batchTrailer.setAmountOfDebits(this.totalBatchDebitAmount);
        batchTrailer.setAmountOfCredits(this.totalBatchCreditAmount);
        batchTrailer.setNumberOfDebits(this.numberOfDebits);
        batchTrailer.setNumberOfCredits(this.numberOfCredits);
        return batchTrailer;
    }
    public TransmissionTrailer createTransmissionTrailer(int sequenceNumber)
    {
        TransmissionTrailer transmissionTrailer = new TransmissionTrailer();
        transmissionTrailer.setSequenceNumber(sequenceNumber);
        transmissionTrailer.setAmountOfDebits(this.totalBatchDebitAmount);
        transmissionTrailer.setAmountOfCredits(this.totalBatchCreditAmount);
        return transmissionTrailer;
    }
}
