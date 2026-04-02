class PostMortemReportExecutor {

    public static void main(String[] caseStudy) {

        PostMortemReport report1 = new PostMortemReport();
        report1.setReportId(201);
        report1.setIncidentTitle("Database Connection Pool Exhaustion");
        report1.setAffectedService("Payment Processing API");
        report1.setSeverity("High");
        report1.setStartTime("2026‑04‑01 10:15 UTC");
        report1.setEndTime("2026‑04‑01 11:45 UTC");
        report1.setRootCauseFixed(true);

        System.out.println("The report id is : " + report1.getReportId());
        System.out.println("The incident title is : " + report1.getIncidentTitle());
        System.out.println("The affected service is : " + report1.getAffectedService());
        System.out.println("The severity is : " + report1.getSeverity());
        System.out.println("The start time is : " + report1.getStartTime());
        System.out.println("The end time is : " + report1.getEndTime());
        System.out.println("The root cause fixed status is : " + report1.isRootCauseFixed());
        System.out.println();

        PostMortemReport report2 = new PostMortemReport();
        report2.setReportId(202);
        report2.setIncidentTitle("Authentication Service Outage");
        report2.setAffectedService("Frontend Login Portal");
        report2.setSeverity("High");
        report2.setStartTime("2026‑03‑28 08:30 UTC");
        report2.setEndTime("2026‑03‑28 09:10 UTC");
        report2.setRootCauseFixed(true);

        System.out.println("The report id is : " + report2.getReportId());
        System.out.println("The incident title is : " + report2.getIncidentTitle());
        System.out.println("The affected service is : " + report2.getAffectedService());
        System.out.println("The severity is : " + report2.getSeverity());
        System.out.println("The start time is : " + report2.getStartTime());
        System.out.println("The end time is : " + report2.getEndTime());
        System.out.println("The root cause fixed status is : " + report2.isRootCauseFixed());
        System.out.println();

        PostMortemReport report3 = new PostMortemReport();
        report3.setReportId(203);
        report3.setIncidentTitle("Cache Server Overloaded");
        report3.setAffectedService("Product Search Engine");
        report3.setSeverity("Medium");
        report3.setStartTime("2026‑03‑25 14:05 UTC");
        report3.setEndTime("2026‑03‑25 14:35 UTC");
        report3.setRootCauseFixed(false);

        System.out.println("The report id is : " + report3.getReportId());
        System.out.println("The incident title is : " + report3.getIncidentTitle());
        System.out.println("The affected service is : " + report3.getAffectedService());
        System.out.println("The severity is : " + report3.getSeverity());
        System.out.println("The start time is : " + report3.getStartTime());
        System.out.println("The end time is : " + report3.getEndTime());
        System.out.println("The root cause fixed status is : " + report3.isRootCauseFixed());
        System.out.println();

        PostMortemReport report4 = new PostMortemReport();
        report4.setReportId(204);
        report4.setIncidentTitle("DNS Misconfiguration");
        report4.setAffectedService("Main Website");
        report4.setSeverity("High");
        report4.setStartTime("2026‑03‑20 12:10 UTC");
        report4.setEndTime("2026‑03‑20 12:25 UTC");
        report4.setRootCauseFixed(true);

        System.out.println("The report id is : " + report4.getReportId());
        System.out.println("The incident title is : " + report4.getIncidentTitle());
        System.out.println("The affected service is : " + report4.getAffectedService());
        System.out.println("The severity is : " + report4.getSeverity());
        System.out.println("The start time is : " + report4.getStartTime());
        System.out.println("The end time is : " + report4.getEndTime());
        System.out.println("The root cause fixed status is : " + report4.isRootCauseFixed());
        System.out.println();

        PostMortemReport report5 = new PostMortemReport();
        report5.setReportId(205);
        report5.setIncidentTitle("Payment Gateway Timeout");
        report5.setAffectedService("Checkout Flow");
        report5.setSeverity("High");
        report5.setStartTime("2026‑03‑18 16:45 UTC");
        report5.setEndTime("2026‑03‑18 17:30 UTC");
        report5.setRootCauseFixed(false);

        System.out.println("The report id is : " + report5.getReportId());
        System.out.println("The incident title is : " + report5.getIncidentTitle());
        System.out.println("The affected service is : " + report5.getAffectedService());
        System.out.println("The severity is : " + report5.getSeverity());
        System.out.println("The start time is : " + report5.getStartTime());
        System.out.println("The end time is : " + report5.getEndTime());
        System.out.println("The root cause fixed status is : " + report5.isRootCauseFixed());
        System.out.println();

        PostMortemReport report6 = new PostMortemReport();
        report6.setReportId(206);
        report6.setIncidentTitle("Email Service Failure");
        report6.setAffectedService("User Notifications");
        report6.setSeverity("Medium");
        report6.setStartTime("2026‑03‑15 09:20 UTC");
        report6.setEndTime("2026‑03‑15 10:00 UTC");
        report6.setRootCauseFixed(true);

        System.out.println("The report id is : " + report6.getReportId());
        System.out.println("The incident title is : " + report6.getIncidentTitle());
        System.out.println("The affected service is : " + report6.getAffectedService());
        System.out.println("The severity is : " + report6.getSeverity());
        System.out.println("The start time is : " + report6.getStartTime());
        System.out.println("The end time is : " + report6.getEndTime());
        System.out.println("The root cause fixed status is : " + report6.isRootCauseFixed());
        System.out.println();

        PostMortemReport report7 = new PostMortemReport();
        report7.setReportId(207);
        report7.setIncidentTitle("Search API Latency Spike");
        report7.setAffectedService("Search Suggestions");
        report7.setSeverity("Medium");
        report7.setStartTime("2026‑03‑12 11:30 UTC");
        report7.setEndTime("2026‑03‑12 12:10 UTC");
        report7.setRootCauseFixed(false);

        System.out.println("The report id is : " + report7.getReportId());
        System.out.println("The incident title is : " + report7.getIncidentTitle());
        System.out.println("The affected service is : " + report7.getAffectedService());
        System.out.println("The severity is : " + report7.getSeverity());
        System.out.println("The start time is : " + report7.getStartTime());
        System.out.println("The end time is : " + report7.getEndTime());
        System.out.println("The root cause fixed status is : " + report7.isRootCauseFixed());
        System.out.println();

        PostMortemReport report8 = new PostMortemReport();
        report8.setReportId(208);
        report8.setIncidentTitle("Mobile App Crash Loop");
        report8.setAffectedService("Android App");
        report8.setSeverity("High");
        report8.setStartTime("2026‑03‑10 07:15 UTC");
        report8.setEndTime("2026‑03‑10 08:00 UTC");
        report8.setRootCauseFixed(true);

        System.out.println("The report id is : " + report8.getReportId());
        System.out.println("The incident title is : " + report8.getIncidentTitle());
        System.out.println("The affected service is : " + report8.getAffectedService());
        System.out.println("The severity is : " + report8.getSeverity());
        System.out.println("The start time is : " + report8.getStartTime());
        System.out.println("The end time is : " + report8.getEndTime());
        System.out.println("The root cause fixed status is : " + report8.isRootCauseFixed());
        System.out.println();

        PostMortemReport report9 = new PostMortemReport();
        report9.setReportId(209);
        report9.setIncidentTitle("CDN Misconfiguration");
        report9.setAffectedService("Static Assets");
        report9.setSeverity("Low");
        report9.setStartTime("2026‑03‑05 13:40 UTC");
        report9.setEndTime("2026‑03‑05 13:55 UTC");
        report9.setRootCauseFixed(true);

        System.out.println("The report id is : " + report9.getReportId());
        System.out.println("The incident title is : " + report9.getIncidentTitle());
        System.out.println("The affected service is : " + report9.getAffectedService());
        System.out.println("The severity is : " + report9.getSeverity());
        System.out.println("The start time is : " + report9.getStartTime());
        System.out.println("The end time is : " + report9.getEndTime());
        System.out.println("The root cause fixed status is : " + report9.isRootCauseFixed());
        System.out.println();

        PostMortemReport report10 = new PostMortemReport();
        report10.setReportId(210);
        report10.setIncidentTitle("Producer‑Consumer Queue Deadlock");
        report10.setAffectedService("Order Processing Pipeline");
        report10.setSeverity("High");
        report10.setStartTime("2026‑03‑01 15:00 UTC");
        report10.setEndTime("2026‑03‑01 16:20 UTC");
        report10.setRootCauseFixed(false);

        System.out.println("The report id is : " + report10.getReportId());
        System.out.println("The incident title is : " + report10.getIncidentTitle());
        System.out.println("The affected service is : " + report10.getAffectedService());
        System.out.println("The severity is : " + report10.getSeverity());
        System.out.println("The start time is : " + report10.getStartTime());
        System.out.println("The end time is : " + report10.getEndTime());
        System.out.println("The root cause fixed status is : " + report10.isRootCauseFixed());
    }
}