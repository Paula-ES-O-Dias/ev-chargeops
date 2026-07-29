ALTER TABLE charging_sessions
    ADD CONSTRAINT chk_charging_sessions_status
        CHECK (
            status IN (
                       'IN_PROGRESS',
                       'COMPLETED',
                       'CANCELLED'
                )
            );