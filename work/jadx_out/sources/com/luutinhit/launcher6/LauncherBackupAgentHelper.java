package com.luutinhit.launcher6;

import android.app.backup.BackupAgentHelper;
import android.app.backup.BackupDataInput;
import android.app.backup.BackupManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.ParcelFileDescriptor;
import java.util.HashSet;
import k3.C1868b;
import s3.C2116e;

/* loaded from: classes.dex */
public class LauncherBackupAgentHelper extends BackupAgentHelper {

    /* renamed from: a, reason: collision with root package name */
    public C1565d2 f17118a;

    public static void a(Context context) {
        SharedPreferences u4 = f3.u(context);
        long currentTimeMillis = System.currentTimeMillis();
        long j6 = u4.getLong("backup_manager_last_notified", 0L);
        if (currentTimeMillis >= j6 && currentTimeMillis < j6) {
            return;
        }
        BackupManager.dataChanged(context.getPackageName());
        u4.edit().putLong("backup_manager_last_notified", currentTimeMillis).apply();
    }

    @Override // android.app.backup.BackupAgent
    public final void onCreate() {
        super.onCreate();
        C1565d2 c1565d2 = new C1565d2(this);
        this.f17118a = c1565d2;
        addHelper("L", c1565d2);
    }

    @Override // android.app.backup.BackupAgentHelper, android.app.backup.BackupAgent
    public final void onRestore(BackupDataInput backupDataInput, int i6, ParcelFileDescriptor parcelFileDescriptor) {
        boolean z5;
        if (f3.f18258k) {
            T1.e().a();
            boolean z6 = false;
            try {
                super.onRestore(backupDataInput, i6, parcelFileDescriptor);
                Cursor query = getContentResolver().query(AbstractC1677z2.f19645a, null, null, null, null);
                z5 = query.moveToNext();
                query.close();
            } catch (Exception unused) {
                z5 = false;
            }
            if (z5 && this.f17118a.f18007o) {
                f3.u(T1.e().getContext()).edit().remove("EMPTY_DATABASE_CREATED").apply();
                f3.u(this).edit().putBoolean("cling_gel.workspace.dismissed", true).apply();
                if (this.f17118a.f18008p <= 3) {
                    C1661v2.B(T1.e().f17150l.getWritableDatabase(), false);
                }
                if (C2116e.f24041q) {
                    if (this.f17118a.f18005m != null) {
                        z6 = true;
                    }
                    if (z6) {
                        Context applicationContext = getApplicationContext();
                        C1565d2 c1565d2 = this.f17118a;
                        HashSet hashSet = c1565d2.f18006n;
                        C1868b c1868b = c1565d2.f18005m;
                        f3.u(applicationContext).edit().putString("migration_src_workspace_size", C2116e.e((int) c1868b.f22057c, (int) c1868b.f22056b)).putString("migration_src_hotseat_size", C2116e.e((int) c1868b.f22058d, c1868b.e)).putStringSet("migration_widget_min_size", hashSet).apply();
                    }
                }
                C1661v2 c1661v2 = T1.e().f17150l;
                c1661v2.l(c1661v2.getWritableDatabase());
                return;
            }
            T1.e().a();
        }
    }
}
