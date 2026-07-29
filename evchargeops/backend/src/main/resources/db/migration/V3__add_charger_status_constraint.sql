ALTER TABLE chargers
    ADD CONSTRAINT chk_chargers_status
        CHECK (
            status IN (
                       'AVAILABLE',
                       'IN_USE',
                       'MAINTENANCE',
                       'OUT_OF_SERVICE'
                )
            );