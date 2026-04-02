class CaseEvidenceExecutor {

    public static void main(String[] forensic) {

        CaseEvidence docEvidence = new CaseEvidence();
        docEvidence.setEvidenceId(7001);
        docEvidence.setCaseNumber("CASE-001-2026");
        docEvidence.setEvidenceType("Document");
        docEvidence.setDescription("Bank statement showing suspicious transactions");
        docEvidence.setCollectedBy("Officer Alok");
        docEvidence.setCollectionDate("2026-02-15");
        docEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + docEvidence.getEvidenceId());
        System.out.println("The case number is : " + docEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + docEvidence.getEvidenceType());
        System.out.println("The description is : " + docEvidence.getDescription());
        System.out.println("The collected by is : " + docEvidence.getCollectedBy());
        System.out.println("The collection date is : " + docEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + docEvidence.isAdmissible());
        System.out.println();

        CaseEvidence photoEvidence = new CaseEvidence();
        photoEvidence.setEvidenceId(7002);
        photoEvidence.setCaseNumber("CASE-002-2026");
        photoEvidence.setEvidenceType("Photo");
        photoEvidence.setDescription("Surveillance camera capture of the suspect");
        photoEvidence.setCollectedBy("Officer Priya");
        photoEvidence.setCollectionDate("2026-03-01");
        photoEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + photoEvidence.getEvidenceId());
        System.out.println("The case number is : " + photoEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + photoEvidence.getEvidenceType());
        System.out.println("The description is : " + photoEvidence.getDescription());
        System.out.println("The collected by is : " + photoEvidence.getCollectedBy());
        System.out.println("The collection date is : " + photoEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + photoEvidence.isAdmissible());
        System.out.println();

        CaseEvidence videoEvidence = new CaseEvidence();
        videoEvidence.setEvidenceId(7003);
        videoEvidence.setCaseNumber("CASE-003-2026");
        videoEvidence.setEvidenceType("Video");
        videoEvidence.setDescription("CCTV footage from the bank lobby");
        videoEvidence.setCollectedBy("Officer Karthik");
        videoEvidence.setCollectionDate("2026-01-10");
        videoEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + videoEvidence.getEvidenceId());
        System.out.println("The case number is : " + videoEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + videoEvidence.getEvidenceType());
        System.out.println("The description is : " + videoEvidence.getDescription());
        System.out.println("The collected by is : " + videoEvidence.getCollectedBy());
        System.out.println("The collection date is : " + videoEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + videoEvidence.isAdmissible());
        System.out.println();

        CaseEvidence witnessEvidence = new CaseEvidence();
        witnessEvidence.setEvidenceId(7004);
        witnessEvidence.setCaseNumber("CASE-004-2026");
        witnessEvidence.setEvidenceType("Witness Statement");
        witnessEvidence.setDescription("Eyewitness account of the robbery");
        witnessEvidence.setCollectedBy("Officer Neha");
        witnessEvidence.setCollectionDate("2026-02-20");
        witnessEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + witnessEvidence.getEvidenceId());
        System.out.println("The case number is : " + witnessEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + witnessEvidence.getEvidenceType());
        System.out.println("The description is : " + witnessEvidence.getDescription());
        System.out.println("The collected by is : " + witnessEvidence.getCollectedBy());
        System.out.println("The collection date is : " + witnessEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + witnessEvidence.isAdmissible());
        System.out.println();

        CaseEvidence digitalEvidence = new CaseEvidence();
        digitalEvidence.setEvidenceId(7005);
        digitalEvidence.setCaseNumber("CASE-005-2026");
        digitalEvidence.setEvidenceType("Digital Data");
        digitalEvidence.setDescription("Mobile phone call logs and location data");
        digitalEvidence.setCollectedBy("Officer Ravi");
        digitalEvidence.setCollectionDate("2026-03-05");
        digitalEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + digitalEvidence.getEvidenceId());
        System.out.println("The case number is : " + digitalEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + digitalEvidence.getEvidenceType());
        System.out.println("The description is : " + digitalEvidence.getDescription());
        System.out.println("The collected by is : " + digitalEvidence.getCollectedBy());
        System.out.println("The collection date is : " + digitalEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + digitalEvidence.isAdmissible());
        System.out.println();

        CaseEvidence physicalEvidence = new CaseEvidence();
        physicalEvidence.setEvidenceId(7006);
        physicalEvidence.setCaseNumber("CASE-006-2026");
        physicalEvidence.setEvidenceType("Physical Object");
        physicalEvidence.setDescription("Recovery of stolen jewelry from the suspect's house");
        physicalEvidence.setCollectedBy("Officer Ajay");
        physicalEvidence.setCollectionDate("2026-02-28");
        physicalEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + physicalEvidence.getEvidenceId());
        System.out.println("The case number is : " + physicalEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + physicalEvidence.getEvidenceType());
        System.out.println("The description is : " + physicalEvidence.getDescription());
        System.out.println("The collected by is : " + physicalEvidence.getCollectedBy());
        System.out.println("The collection date is : " + physicalEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + physicalEvidence.isAdmissible());
        System.out.println();

        CaseEvidence chemEvidence = new CaseEvidence();
        chemEvidence.setEvidenceId(7007);
        chemEvidence.setCaseNumber("CASE-007-2026");
        chemEvidence.setEvidenceType("Chemical Analysis");
        chemEvidence.setDescription("Lab report confirming drug traces in the seized material");
        chemEvidence.setCollectedBy("Officer Sneha");
        chemEvidence.setCollectionDate("2026-03-10");
        chemEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + chemEvidence.getEvidenceId());
        System.out.println("The case number is : " + chemEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + chemEvidence.getEvidenceType());
        System.out.println("The description is : " + chemEvidence.getDescription());
        System.out.println("The collected by is : " + chemEvidence.getCollectedBy());
        System.out.println("The collection date is : " + chemEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + chemEvidence.isAdmissible());
        System.out.println();

        CaseEvidence fingerprintEvidence = new CaseEvidence();
        fingerprintEvidence.setEvidenceId(7008);
        fingerprintEvidence.setCaseNumber("CASE-008-2026");
        fingerprintEvidence.setEvidenceType("Fingerprint");
        fingerprintEvidence.setDescription("Fingerprints lifted from the crime scene door");
        fingerprintEvidence.setCollectedBy("Officer Vinod");
        fingerprintEvidence.setCollectionDate("2026-01-25");
        fingerprintEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + fingerprintEvidence.getEvidenceId());
        System.out.println("The case number is : " + fingerprintEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + fingerprintEvidence.getEvidenceType());
        System.out.println("The description is : " + fingerprintEvidence.getDescription());
        System.out.println("The collected by is : " + fingerprintEvidence.getCollectedBy());
        System.out.println("The collection date is : " + fingerprintEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + fingerprintEvidence.isAdmissible());
        System.out.println();

        CaseEvidence emailEvidence = new CaseEvidence();
        emailEvidence.setEvidenceId(7009);
        emailEvidence.setCaseNumber("CASE-009-2026");
        emailEvidence.setEvidenceType("Email");
        emailEvidence.setDescription("Emails showing conspiracy between suspects");
        emailEvidence.setCollectedBy("Officer Shreya");
        emailEvidence.setCollectionDate("2026-03-12");
        emailEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + emailEvidence.getEvidenceId());
        System.out.println("The case number is : " + emailEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + emailEvidence.getEvidenceType());
        System.out.println("The description is : " + emailEvidence.getDescription());
        System.out.println("The collected by is : " + emailEvidence.getCollectedBy());
        System.out.println("The collection date is : " + emailEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + emailEvidence.isAdmissible());
        System.out.println();

        CaseEvidence audioEvidence = new CaseEvidence();
        audioEvidence.setEvidenceId(7010);
        audioEvidence.setCaseNumber("CASE-010-2026");
        audioEvidence.setEvidenceType("Audio Recording");
        audioEvidence.setDescription("Wiretap recording of incriminating conversation");
        audioEvidence.setCollectedBy("Officer Sameer");
        audioEvidence.setCollectionDate("2026-02-18");
        audioEvidence.setAdmissible(true);

        System.out.println("The evidence id is : " + audioEvidence.getEvidenceId());
        System.out.println("The case number is : " + audioEvidence.getCaseNumber());
        System.out.println("The evidence type is : " + audioEvidence.getEvidenceType());
        System.out.println("The description is : " + audioEvidence.getDescription());
        System.out.println("The collected by is : " + audioEvidence.getCollectedBy());
        System.out.println("The collection date is : " + audioEvidence.getCollectionDate());
        System.out.println("The admissible status is : " + audioEvidence.isAdmissible());
    }
}