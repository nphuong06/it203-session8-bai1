package org.example.bai1.model;

import jakarta.validation.constraints.NotBlank;

public class AddressDto {
    // Nếu để nếu null sẽ chỉ kiểm tra có nhập giá trị hay không nếu
    // nhập khoảng trắng vẫn sẽ nhận. Giải pháp laf dùng notBlank
    @NotBlank(message = "Tên người nhận không được để trống")
    private String receiverName;

    @NotBlank(message = "Địa chỉ không được thiếu")
    private String detailAddress;

    public AddressDto() {
    }

    public AddressDto(String receiverName, String detailAddress) {
        this.receiverName = receiverName;
        this.detailAddress = detailAddress;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailAddress() {
        return detailAddress;
    }

    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress;
    }
}
