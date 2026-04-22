1. Kịch bản lỗi – LazyInitializationException

   Tình huống xảy ra lỗi

Giả sử:

@OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)

private List<PrescriptionDetail> details;

Luồng xử lý:

Controller gọi Repository:

List<Prescription> list = prescriptionRepository.findAll();

Hibernate chỉ load:

Prescription

details (chưa load vì LAZY)

Session đóng (kết thúc transaction)

Sang Thymeleaf:

<tr th:each="d : ${prescription.details}">

→ Hibernate cố load details nhưng Session đã đóng

Lỗi xảy ra

org.hibernate.LazyInitializationException:

failed to lazily initialize a collection of role:

could not initialize proxy - no Session

Nguyên nhân bản chất

LAZY chỉ load dữ liệu khi truy cập

Nhưng:

Session đã đóng

Không còn kết nối DB

Hibernate không thể query thêm

Cách khắc phục  Fetch JOIN
public List<Prescription> findAllWithDetails() {

return sessionFactory.getCurrentSession()

.createQuery("SELECT DISTINCT p FROM Prescription p LEFT JOIN FETCH p.details", Prescription.class)

.getResultList();

}

Load luôn details trong 1 query

Tránh N+1 query

Dùng tốt với Thymeleaf