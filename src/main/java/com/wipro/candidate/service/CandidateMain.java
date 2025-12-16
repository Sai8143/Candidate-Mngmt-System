package com.wipro.candidate.service;

import java.util.ArrayList;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.dao.CandidateDAO;
import com.wipro.candidate.util.WrongDataException;

public class CandidateMain {

    public String addCandidate(CandidateBean candBean) {

        try {
            // Validation
            if (candBean == null ||
                candBean.getName() == null ||
                candBean.getName().trim().isEmpty() ||
                candBean.getName().length() < 2 ||
                candBean.getM1() < 0 || candBean.getM1() > 100 ||
                candBean.getM2() < 0 || candBean.getM2() > 100 ||
                candBean.getM3() < 0 || candBean.getM3() > 100) {

                throw new WrongDataException();
            }

            CandidateDAO dao = new CandidateDAO();

            // Generate Candidate ID
            String candidateId = dao.generateCandidateId(candBean.getName());
            candBean.setId(candidateId);

            // Calculate total marks
            int total = candBean.getM1() + candBean.getM2() + candBean.getM3();

            // Compute result and grade
            if (total >= 240) {
                candBean.setResult("PASS");
                candBean.setGrade("Distinction");
            } else if (total >= 180) {
                candBean.setResult("PASS");
                candBean.setGrade("First Class");
            } else if (total >= 150) {
                candBean.setResult("PASS");
                candBean.setGrade("Second Class");
            } else if (total >= 105) {
                candBean.setResult("PASS");
                candBean.setGrade("Third Class");
            } else {
                candBean.setResult("FAIL");
                candBean.setGrade("No Grade");
            }

            // Insert into database
            String status = dao.addCandidate(candBean);

            if ("SUCCESS".equals(status)) {
                return candBean.getId() + ":" + candBean.getResult();
            } else {
                return "Error";
            }

        } catch (WrongDataException e) {
            return e.toString(); // "Data Incorrect"
        }
    }

    public ArrayList<CandidateBean> displayAll(String criteria) {

        try {
            if (!(criteria.contains("PASS")
                    || criteria.contains("FAIL")
                    || criteria.contains("ALL"))) {
                throw new WrongDataException();
            }

            CandidateDAO dao = new CandidateDAO();
            return dao.getByResult(criteria);

        } catch (WrongDataException e) {
            return null;
        }
    }

    // ✅ MAIN METHOD – DATA INSERT FROM ECLIPSE TO MYSQL
    public static void main(String[] args) {

        CandidateMain cm = new CandidateMain();

        CandidateBean cb = new CandidateBean();
        cb.setName("Ramesh");
        cb.setM1(85);
        cb.setM2(78);
        cb.setM3(90);

        String result = cm.addCandidate(cb);
        System.out.println(result);
    }
}
