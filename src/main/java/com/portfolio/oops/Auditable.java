package com.portfolio.oops;

/**
 * Secondary interface demonstrating multiple interface implementation and
 * Java interface {@code default} methods.
 */
public interface Auditable {

    /**
     * Returns an audit summary string describing the entity's current state.
     *
     * @return audit summary
     */
    String getAuditSummary();

    /**
     * Formats a standardized audit entry using a default interface method.
     *
     * @param action action performed
     * @return formatted audit message
     */
    default String formatAuditEntry(String action) {
        return "[AUDIT] " + action + " -> " + getAuditSummary();
    }
}
