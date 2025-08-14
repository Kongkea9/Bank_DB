package model.dto;

public record TransactionResponse(
        Integer id,
        String senderName,
        String receiverName,
        Double transferAmount,
        String date
) {

}
