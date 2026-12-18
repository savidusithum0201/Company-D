package com.companyd.feedback.service.report;

import com.companyd.feedback.model.FeedbackSession;
import com.companyd.feedback.model.Report;
import java.io.IOException;
import java.nio.file.Path;

/**
 * Integration contract proposed for G22 Part 2.
 * The other member provides the implementation, including file naming,
 * storage location, and creation of the shared Report object.
 */
public interface ReportStorage {
    // Reserve a unique destination; parent directory must exist.
    Path allocate(FeedbackSession session, String extension) throws IOException;

    // Called only after the report has been written successfully.
    Report complete(FeedbackSession session, Path writtenFile) throws IOException;
}
