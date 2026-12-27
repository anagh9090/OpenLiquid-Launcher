package K0;

import W1.H;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.internal.ads.AbstractC1024o1;
import com.luutinhit.launcher6.leftpage.database.LeftPageWidgetDatabase_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import x0.C2223c;

/* loaded from: classes.dex */
public final class l extends AbstractC1024o1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1839c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0.m f1840d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(LeftPageWidgetDatabase_Impl leftPageWidgetDatabase_Impl) {
        super(2, 2);
        this.f1840d = leftPageWidgetDatabase_Impl;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final void a(C2223c c2223c) {
        switch (this.f1839c) {
            case 0:
                c2223c.l("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c2223c.l("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                c2223c.l("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                c2223c.l("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
                c2223c.l("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                c2223c.l("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
                c2223c.l("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c2223c.l("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                c2223c.l("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c2223c.l("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c2223c.l("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                c2223c.l("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c2223c.l("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                c2223c.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c2223c.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
                return;
            default:
                c2223c.l("CREATE TABLE IF NOT EXISTS `LeftPageWidget` (`widgetId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `layoutId` INTEGER NOT NULL, `order` INTEGER NOT NULL, `size` INTEGER NOT NULL, `type` INTEGER NOT NULL)");
                c2223c.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c2223c.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fc241614abab42898ea133b50fc265df')");
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final void b(C2223c c2223c) {
        int i6 = 0;
        s0.m mVar = this.f1840d;
        switch (this.f1839c) {
            case 0:
                c2223c.l("DROP TABLE IF EXISTS `Dependency`");
                c2223c.l("DROP TABLE IF EXISTS `WorkSpec`");
                c2223c.l("DROP TABLE IF EXISTS `WorkTag`");
                c2223c.l("DROP TABLE IF EXISTS `SystemIdInfo`");
                c2223c.l("DROP TABLE IF EXISTS `WorkName`");
                c2223c.l("DROP TABLE IF EXISTS `WorkProgress`");
                c2223c.l("DROP TABLE IF EXISTS `Preference`");
                int i7 = WorkDatabase_Impl.f6595t;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mVar;
                ArrayList arrayList = workDatabase_Impl.f23959f;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i6 < size) {
                        ((g) workDatabase_Impl.f23959f.get(i6)).getClass();
                        i6++;
                    }
                    return;
                }
                return;
            default:
                c2223c.l("DROP TABLE IF EXISTS `LeftPageWidget`");
                ArrayList arrayList2 = ((LeftPageWidgetDatabase_Impl) mVar).f23959f;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    while (i6 < size2) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((g) obj).getClass();
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final void c(C2223c c2223c) {
        int i6 = 0;
        s0.m mVar = this.f1840d;
        switch (this.f1839c) {
            case 0:
                int i7 = WorkDatabase_Impl.f6595t;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mVar;
                ArrayList arrayList = workDatabase_Impl.f23959f;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i6 < size) {
                        ((g) workDatabase_Impl.f23959f.get(i6)).getClass();
                        i6++;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = ((LeftPageWidgetDatabase_Impl) mVar).f23959f;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    while (i6 < size2) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((g) obj).getClass();
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final void d(C2223c c2223c) {
        int i6 = 0;
        switch (this.f1839c) {
            case 0:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1840d;
                int i7 = WorkDatabase_Impl.f6595t;
                workDatabase_Impl.f23955a = c2223c;
                c2223c.l("PRAGMA foreign_keys = ON");
                ((WorkDatabase_Impl) this.f1840d).k(c2223c);
                ArrayList arrayList = ((WorkDatabase_Impl) this.f1840d).f23959f;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i6 < size) {
                        ((g) ((WorkDatabase_Impl) this.f1840d).f23959f.get(i6)).getClass();
                        g.a(c2223c);
                        i6++;
                    }
                    return;
                }
                return;
            default:
                ((LeftPageWidgetDatabase_Impl) this.f1840d).f23955a = c2223c;
                ((LeftPageWidgetDatabase_Impl) this.f1840d).k(c2223c);
                ArrayList arrayList2 = ((LeftPageWidgetDatabase_Impl) this.f1840d).f23959f;
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    while (i6 < size2) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        ((g) obj).getClass();
                        g.a(c2223c);
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final void e(C2223c c2223c) {
        switch (this.f1839c) {
            case 0:
                e2.e.o(c2223c);
                return;
            default:
                e2.e.o(c2223c);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1024o1
    public final H f(C2223c c2223c) {
        switch (this.f1839c) {
            case 0:
                HashMap hashMap = new HashMap(2);
                hashMap.put("work_spec_id", new u0.a(1, 1, "work_spec_id", "TEXT", null, true));
                hashMap.put("prerequisite_id", new u0.a(2, 1, "prerequisite_id", "TEXT", null, true));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new u0.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                hashSet.add(new u0.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new u0.d("index_Dependency_work_spec_id", Arrays.asList("work_spec_id")));
                hashSet2.add(new u0.d("index_Dependency_prerequisite_id", Arrays.asList("prerequisite_id")));
                u0.e eVar = new u0.e("Dependency", hashMap, hashSet, hashSet2);
                u0.e a6 = u0.e.a(c2223c, "Dependency");
                if (!eVar.equals(a6)) {
                    return new H(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + a6);
                }
                HashMap hashMap2 = new HashMap(25);
                hashMap2.put("id", new u0.a(1, 1, "id", "TEXT", null, true));
                hashMap2.put("state", new u0.a(0, 1, "state", "INTEGER", null, true));
                hashMap2.put("worker_class_name", new u0.a(0, 1, "worker_class_name", "TEXT", null, true));
                hashMap2.put("input_merger_class_name", new u0.a(0, 1, "input_merger_class_name", "TEXT", null, false));
                hashMap2.put("input", new u0.a(0, 1, "input", "BLOB", null, true));
                hashMap2.put("output", new u0.a(0, 1, "output", "BLOB", null, true));
                hashMap2.put("initial_delay", new u0.a(0, 1, "initial_delay", "INTEGER", null, true));
                hashMap2.put("interval_duration", new u0.a(0, 1, "interval_duration", "INTEGER", null, true));
                hashMap2.put("flex_duration", new u0.a(0, 1, "flex_duration", "INTEGER", null, true));
                hashMap2.put("run_attempt_count", new u0.a(0, 1, "run_attempt_count", "INTEGER", null, true));
                hashMap2.put("backoff_policy", new u0.a(0, 1, "backoff_policy", "INTEGER", null, true));
                hashMap2.put("backoff_delay_duration", new u0.a(0, 1, "backoff_delay_duration", "INTEGER", null, true));
                hashMap2.put("period_start_time", new u0.a(0, 1, "period_start_time", "INTEGER", null, true));
                hashMap2.put("minimum_retention_duration", new u0.a(0, 1, "minimum_retention_duration", "INTEGER", null, true));
                hashMap2.put("schedule_requested_at", new u0.a(0, 1, "schedule_requested_at", "INTEGER", null, true));
                hashMap2.put("run_in_foreground", new u0.a(0, 1, "run_in_foreground", "INTEGER", null, true));
                hashMap2.put("out_of_quota_policy", new u0.a(0, 1, "out_of_quota_policy", "INTEGER", null, true));
                hashMap2.put("required_network_type", new u0.a(0, 1, "required_network_type", "INTEGER", null, false));
                hashMap2.put("requires_charging", new u0.a(0, 1, "requires_charging", "INTEGER", null, true));
                hashMap2.put("requires_device_idle", new u0.a(0, 1, "requires_device_idle", "INTEGER", null, true));
                hashMap2.put("requires_battery_not_low", new u0.a(0, 1, "requires_battery_not_low", "INTEGER", null, true));
                hashMap2.put("requires_storage_not_low", new u0.a(0, 1, "requires_storage_not_low", "INTEGER", null, true));
                hashMap2.put("trigger_content_update_delay", new u0.a(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
                hashMap2.put("trigger_max_content_delay", new u0.a(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
                hashMap2.put("content_uri_triggers", new u0.a(0, 1, "content_uri_triggers", "BLOB", null, false));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(2);
                hashSet4.add(new u0.d("index_WorkSpec_schedule_requested_at", Arrays.asList("schedule_requested_at")));
                hashSet4.add(new u0.d("index_WorkSpec_period_start_time", Arrays.asList("period_start_time")));
                u0.e eVar2 = new u0.e("WorkSpec", hashMap2, hashSet3, hashSet4);
                u0.e a7 = u0.e.a(c2223c, "WorkSpec");
                if (!eVar2.equals(a7)) {
                    return new H(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + a7);
                }
                HashMap hashMap3 = new HashMap(2);
                hashMap3.put("tag", new u0.a(1, 1, "tag", "TEXT", null, true));
                hashMap3.put("work_spec_id", new u0.a(2, 1, "work_spec_id", "TEXT", null, true));
                HashSet hashSet5 = new HashSet(1);
                hashSet5.add(new u0.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new u0.d("index_WorkTag_work_spec_id", Arrays.asList("work_spec_id")));
                u0.e eVar3 = new u0.e("WorkTag", hashMap3, hashSet5, hashSet6);
                u0.e a8 = u0.e.a(c2223c, "WorkTag");
                if (!eVar3.equals(a8)) {
                    return new H(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + a8);
                }
                HashMap hashMap4 = new HashMap(2);
                hashMap4.put("work_spec_id", new u0.a(1, 1, "work_spec_id", "TEXT", null, true));
                hashMap4.put("system_id", new u0.a(0, 1, "system_id", "INTEGER", null, true));
                HashSet hashSet7 = new HashSet(1);
                hashSet7.add(new u0.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                u0.e eVar4 = new u0.e("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
                u0.e a9 = u0.e.a(c2223c, "SystemIdInfo");
                if (!eVar4.equals(a9)) {
                    return new H(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + a9);
                }
                HashMap hashMap5 = new HashMap(2);
                hashMap5.put("name", new u0.a(1, 1, "name", "TEXT", null, true));
                hashMap5.put("work_spec_id", new u0.a(2, 1, "work_spec_id", "TEXT", null, true));
                HashSet hashSet8 = new HashSet(1);
                hashSet8.add(new u0.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                HashSet hashSet9 = new HashSet(1);
                hashSet9.add(new u0.d("index_WorkName_work_spec_id", Arrays.asList("work_spec_id")));
                u0.e eVar5 = new u0.e("WorkName", hashMap5, hashSet8, hashSet9);
                u0.e a10 = u0.e.a(c2223c, "WorkName");
                if (!eVar5.equals(a10)) {
                    return new H(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + a10);
                }
                HashMap hashMap6 = new HashMap(2);
                hashMap6.put("work_spec_id", new u0.a(1, 1, "work_spec_id", "TEXT", null, true));
                hashMap6.put("progress", new u0.a(0, 1, "progress", "BLOB", null, true));
                HashSet hashSet10 = new HashSet(1);
                hashSet10.add(new u0.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                u0.e eVar6 = new u0.e("WorkProgress", hashMap6, hashSet10, new HashSet(0));
                u0.e a11 = u0.e.a(c2223c, "WorkProgress");
                if (!eVar6.equals(a11)) {
                    return new H(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + a11);
                }
                HashMap hashMap7 = new HashMap(2);
                hashMap7.put("key", new u0.a(1, 1, "key", "TEXT", null, true));
                hashMap7.put("long_value", new u0.a(0, 1, "long_value", "INTEGER", null, false));
                u0.e eVar7 = new u0.e("Preference", hashMap7, new HashSet(0), new HashSet(0));
                u0.e a12 = u0.e.a(c2223c, "Preference");
                if (!eVar7.equals(a12)) {
                    return new H(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + a12);
                }
                return new H(true, (String) null);
            default:
                HashMap hashMap8 = new HashMap(5);
                hashMap8.put("widgetId", new u0.a(1, 1, "widgetId", "INTEGER", null, true));
                hashMap8.put("layoutId", new u0.a(0, 1, "layoutId", "INTEGER", null, true));
                hashMap8.put("order", new u0.a(0, 1, "order", "INTEGER", null, true));
                hashMap8.put("size", new u0.a(0, 1, "size", "INTEGER", null, true));
                hashMap8.put("type", new u0.a(0, 1, "type", "INTEGER", null, true));
                u0.e eVar8 = new u0.e("LeftPageWidget", hashMap8, new HashSet(0), new HashSet(0));
                u0.e a13 = u0.e.a(c2223c, "LeftPageWidget");
                if (!eVar8.equals(a13)) {
                    return new H(false, "LeftPageWidget(com.luutinhit.launcher6.leftpage.model.LeftPageWidget).\n Expected:\n" + eVar8 + "\n Found:\n" + a13);
                }
                return new H(true, (String) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(WorkDatabase_Impl workDatabase_Impl) {
        super(12, 2);
        this.f1840d = workDatabase_Impl;
    }
}
