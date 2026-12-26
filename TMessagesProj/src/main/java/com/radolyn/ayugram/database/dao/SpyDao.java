
package com.radolyn.ayugram.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.radolyn.ayugram.database.entities.SpyLastSeen;
import com.radolyn.ayugram.database.entities.SpyMessageContentsRead;
import com.radolyn.ayugram.database.entities.SpyMessageRead;

import java.util.List;

@Dao
public interface SpyDao {
    @Insert
    void insert(SpyMessageRead read);

    @Insert
    void insert(SpyMessageContentsRead contentsRead);

    @Query("SELECT * FROM SpyMessageRead WHERE userId = :userId AND dialogId = :dialogId AND messageId = :messageId LIMIT 1")
    SpyMessageRead getMessageRead(long userId, long dialogId, int messageId);

    @Query("SELECT * FROM SpyMessageContentsRead WHERE userId = :userId AND dialogId = :dialogId AND messageId = :messageId LIMIT 1")
    SpyMessageContentsRead getMessageContentsRead(long userId, long dialogId, int messageId);

    @Query("DELETE FROM SpyMessageRead WHERE entityCreateDate < :cutoff")
    void deleteOldReads(int cutoff);

    @Query("DELETE FROM SpyMessageContentsRead WHERE entityCreateDate < :cutoff")
    void deleteOldContentsRead(int cutoff);

    @Query("DELETE FROM SpyMessageRead WHERE userId = :userId AND dialogId = :dialogId")
    void deleteForDialog(long userId, long dialogId);

    @Query("DELETE FROM SpyMessageContentsRead WHERE userId = :userId AND dialogId = :dialogId")
    void deleteContentsForDialog(long userId, long dialogId);

    @Query("DELETE FROM SpyMessageRead")
    void deleteAll();

    @Query("DELETE FROM SpyMessageContentsRead")
    void deleteAllContents();

    @Query("SELECT COUNT(*) FROM SpyMessageRead")
    int getReadCount();

    @Query("SELECT COUNT(*) FROM SpyMessageContentsRead")
    int getContentsReadCount();

    @Query("SELECT * FROM SpyLastSeen")
    List<SpyLastSeen> getAllLastSeen();

    @Query("DELETE FROM SpyLastSeen WHERE lastSeenDate < :cutoff")
    void deleteOldLastSeen(int cutoff);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void upsertLastSeenAll(List<SpyLastSeen> entities);

    @Query("SELECT COUNT(*) FROM SpyLastSeen")
    int getLastSeenCount();

    @Query("DELETE FROM SpyLastSeen")
    void deleteAllLastSeen();

    @Query("SELECT DISTINCT dialogId FROM SpyMessageRead WHERE userId = :userId")
    List<Long> getReadDialogIds(long userId);

    @Query("SELECT DISTINCT dialogId FROM SpyMessageContentsRead WHERE userId = :userId")
    List<Long> getContentsReadDialogIds(long userId);

    @Query("SELECT COUNT(*) FROM SpyMessageRead WHERE userId = :userId AND dialogId = :dialogId")
    int getReadCountForDialog(long userId, long dialogId);

    @Query("SELECT COUNT(*) FROM SpyMessageContentsRead WHERE userId = :userId AND dialogId = :dialogId")
    int getContentsReadCountForDialog(long userId, long dialogId);

    @Query("SELECT userId FROM SpyLastSeen")
    List<Long> getLastSeenUserIds();

    @Query("DELETE FROM SpyLastSeen WHERE userId = :userId")
    void deleteLastSeenForUser(long userId);

    @Query("SELECT DISTINCT userId FROM SpyMessageRead")
    List<Long> getReadUserIds();

    @Query("SELECT DISTINCT userId FROM SpyMessageContentsRead")
    List<Long> getContentsReadUserIds();

    @Query("SELECT COUNT(*) FROM SpyMessageRead WHERE userId = :userId")
    int getReadCountForUser(long userId);

    @Query("SELECT COUNT(*) FROM SpyMessageContentsRead WHERE userId = :userId")
    int getContentsReadCountForUser(long userId);
}
