package org.denzhe;

import net.lemnik.eodsql.BaseQuery;
import net.lemnik.eodsql.Update;

public interface GoalDai extends BaseQuery {
    @Update("INSERT INTO goals (title,user) VALUES (?{1.title},?{1.user})")
    void saveGoal(GoalDo goal);
}
