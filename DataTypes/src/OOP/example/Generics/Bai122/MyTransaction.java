package OOP.example.Generics.Bai122;

public class MyTransaction<ID, AMOUNT, STATUS> {

  private ID transactionId; // Mã giao dịch, có thể là Integer hoặc String

  private AMOUNT amount; // Số tiền, có thể là Double hoặc Integer.

  private STATUS status; // Trạng thái, có thể là String ("SUCCESS", "FAILED") hoặc Enum TransactionStatus.

  public MyTransaction(ID transactionId, AMOUNT amount, STATUS status) {
    this.transactionId = transactionId;
    this.amount = amount;
    this.status = status;
  }

  public ID getTransactionId() {
    return transactionId;
  }

  public void setTransactionId(ID transactionId) {
    this.transactionId = transactionId;
  }

  public AMOUNT getAmount() {
    return amount;
  }

  public void setAmount(AMOUNT amount) {
    this.amount = amount;
  }

  public STATUS getStatus() {
    return status;
  }

  public void setStatus(STATUS status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return "MyTransaction{" +
        "transactionId=" + transactionId +
        ", amount=" + amount +
        ", status=" + status +
        '}';
  }
}
