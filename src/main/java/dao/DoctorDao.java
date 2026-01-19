package dao;

import configuration.SessionFactoryUtil;
import dto.BoxDto;
import dto.DoctorDto;
import dto.HorseProcedureDto;
import dto.ProcedureDto;
import entity.Box;
import entity.Doctor;
import entity.HorseProcedure;
import entity.Procedure;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.HashSet;
import java.util.List;

public class DoctorDao {
    public static void createDoctor(DoctorDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Doctor doctor = new Doctor();
            doctor.setName(dto.getName());

            session.persist(doctor);
            transaction.commit();
        }
    }

    public static void createDoctorHorseProcedure(DoctorDto doctorDto, HorseProcedureDto horseProcedureDto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Doctor doctor = new Doctor();
            doctor.setName(doctorDto.getName());

            HorseProcedure horseProcedure = new HorseProcedure();

            horseProcedure.setDoctor(doctor);

            doctor.setHorseProcedures(new HashSet<>());
            doctor.getHorseProcedures().add(horseProcedure);

            session.persist(doctor);
            session.persist(doctor);

            transaction.commit();
        }
    }

    public static List<DoctorDto> getDoctors() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.DoctorDto(d.id, d.name)" +
                            " FROM Doctor d", DoctorDto.class)
                    .getResultList();
        }
    }

    public static DoctorDto getDoctor(int id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT new dto.DoctorDto(d.id, d.name) " +
                            "FROM Doctor d WHERE d.id = :id", DoctorDto.class)
                    .setParameter("id", id)
                    .getSingleResult();
        }
    }

    public static void updateDoctor(long id, DoctorDto dto) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Doctor doctor = session.find(Doctor.class, id);
            doctor.setName(dto.getName());

            session.persist(doctor);
            transaction.commit();
        }
    }

    public static void deleteDoctor(long id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Doctor doctor = session.find(Doctor.class, id);
            session.remove(doctor);
            transaction.commit();
        }
    }
}
