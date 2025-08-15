package model;


import lombok.*;

@Setter
@ToString
@AllArgsConstructor
@Getter
@NoArgsConstructor

public class ItemInfo {
    private String itemCode;
    private String description;
    private String packSize;
    private double unitPrice;
    private Integer qtyOnHand;
}
