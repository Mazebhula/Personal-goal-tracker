package org.denzhe;

import net.lemnik.eodsql.ResultColumn;

public class GoalDo {
    @ResultColumn("goalTitle")
    private String title;

    @ResultColumn("user")
    private String user;
}
