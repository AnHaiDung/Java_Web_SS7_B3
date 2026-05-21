1. I/O
   - Input (Đầu vào): Mã OTP (String otp) do người dùng nhập vào khi gọi hàm.
   - Output (Đầu ra): 
     + Nếu OTP đúng: Tiếp tục cho chạy hàm và trả về thông báo thành công (Ví dụ: "Rút tiền thành công").
     + Nếu OTP sai hoặc bị trống: Chặn lại ngay và trả về câu báo lỗi (Ví dụ: "Sai OTP", "OTP không được để trống").
2. Tại sao dùng Custom Annotation (@RequiresOTP)"
   - Tường minh : Nhìn vào code thấy ngay chữ @RequiresOTP đập vào mắt là biết hàm có bảo mật, không cần mò vào file Aspect để kiểm tra cấu hình.
   - Linh hoạt : Không bắt buộc phải đặt tên hàm theo quy luật (như add*, delete*). Cần bảo mật hàm nào chỉ việc "dán nhãn" lên đầu hàm đó, cực kỳ nhanh gọn.