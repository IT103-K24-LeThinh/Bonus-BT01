package com.re.bt01.repository;

import com.re.bt01.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository {
    private static List<Doctor> doctors = new ArrayList<>();

    static {
        doctors.add(new Doctor(1, "Nguyễn Văn A", "Tim mạch", 10, "0901234567", "Hà Nội", "anh1.png"));
        doctors.add(new Doctor(2, "Trần Thị B", "Nha khoa", 8, "0902345678", "TP HCM", "anh2.png"));
        doctors.add(new Doctor(3, "Lê Văn C", "Ngoại khoa", 12, "0903456789", "Đà Nẵng", "anh3.png"));
        doctors.add(new Doctor(4, "Phạm Thị D", "Nội khoa", 6, "0904567890", "Hải Phòng", "anh4.png"));
        doctors.add(new Doctor(5, "Đỗ Văn E", "Mắt", 15, "0905678901", "Cần Thơ", "anh5.png"));
    }

    public List<Doctor> getAllDoctors() {
        return doctors;
    }
}
