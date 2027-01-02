# Write your MySQL query statement below
Select patient_id, patient_name, conditions from Patients
where conditions Like "DIAB1%" OR conditions Like '% DIAB1%';