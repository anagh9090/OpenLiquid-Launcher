package androidx.work.impl.workers;

import J0.c;
import J0.l;
import J0.m;
import J0.n;
import Q0.d;
import Q0.i;
import Q0.j;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import g2.e;
import g2.g;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import m2.h;

/* loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {
    static {
        n.e("DiagnosticsWrkr");
    }

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String a(h hVar, g gVar, e eVar, ArrayList arrayList) {
        String str;
        Integer num;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 23) {
            str = "Job Id";
        } else {
            str = "Alarm Id";
        }
        sb.append("\n Id \t Class Name\t " + str + "\t State\t Unique Name\t Tags\t");
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            i iVar = (i) obj;
            d y5 = eVar.y(iVar.f2676a);
            if (y5 != null) {
                num = Integer.valueOf(y5.f2669b);
            } else {
                num = null;
            }
            String str3 = iVar.f2676a;
            hVar.getClass();
            s0.n g = s0.n.g(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str3 == null) {
                g.h(1);
            } else {
                g.f(1, str3);
            }
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) hVar.f22687l;
            workDatabase_Impl.b();
            Cursor l2 = workDatabase_Impl.l(g);
            try {
                ArrayList arrayList2 = new ArrayList(l2.getCount());
                while (l2.moveToNext()) {
                    arrayList2.add(l2.getString(0));
                }
                l2.close();
                g.j();
                ArrayList J2 = gVar.J(iVar.f2676a);
                String join = TextUtils.join(",", arrayList2);
                String join2 = TextUtils.join(",", J2);
                String str4 = iVar.f2676a;
                String str5 = iVar.f2678c;
                switch (iVar.f2677b) {
                    case 1:
                        str2 = "ENQUEUED";
                        break;
                    case 2:
                        str2 = "RUNNING";
                        break;
                    case 3:
                        str2 = "SUCCEEDED";
                        break;
                    case 4:
                        str2 = "FAILED";
                        break;
                    case 5:
                        str2 = "BLOCKED";
                        break;
                    case 6:
                        str2 = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sb.append("\n" + str4 + "\t " + str5 + "\t " + num + "\t " + str2 + "\t " + join + "\t " + join2 + "\t");
            } catch (Throwable th) {
                l2.close();
                g.j();
                throw th;
            }
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public final m doWork() {
        s0.n nVar;
        e eVar;
        h hVar;
        g gVar;
        int i6;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        WorkDatabase workDatabase = K0.m.Z(getApplicationContext()).f1846m;
        j t5 = workDatabase.t();
        h r5 = workDatabase.r();
        g u4 = workDatabase.u();
        e q5 = workDatabase.q();
        long currentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        t5.getClass();
        s0.n g = s0.n.g(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC");
        g.o(1, currentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) t5.f2692a;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            int G4 = com.bumptech.glide.e.G(l2, "required_network_type");
            int G5 = com.bumptech.glide.e.G(l2, "requires_charging");
            int G6 = com.bumptech.glide.e.G(l2, "requires_device_idle");
            int G7 = com.bumptech.glide.e.G(l2, "requires_battery_not_low");
            int G8 = com.bumptech.glide.e.G(l2, "requires_storage_not_low");
            int G9 = com.bumptech.glide.e.G(l2, "trigger_content_update_delay");
            int G10 = com.bumptech.glide.e.G(l2, "trigger_max_content_delay");
            int G11 = com.bumptech.glide.e.G(l2, "content_uri_triggers");
            int G12 = com.bumptech.glide.e.G(l2, "id");
            int G13 = com.bumptech.glide.e.G(l2, "state");
            int G14 = com.bumptech.glide.e.G(l2, "worker_class_name");
            nVar = g;
            try {
                int G15 = com.bumptech.glide.e.G(l2, "input_merger_class_name");
                int G16 = com.bumptech.glide.e.G(l2, "input");
                int G17 = com.bumptech.glide.e.G(l2, "output");
                int G18 = com.bumptech.glide.e.G(l2, "initial_delay");
                int G19 = com.bumptech.glide.e.G(l2, "interval_duration");
                int G20 = com.bumptech.glide.e.G(l2, "flex_duration");
                int G21 = com.bumptech.glide.e.G(l2, "run_attempt_count");
                int G22 = com.bumptech.glide.e.G(l2, "backoff_policy");
                int G23 = com.bumptech.glide.e.G(l2, "backoff_delay_duration");
                int G24 = com.bumptech.glide.e.G(l2, "period_start_time");
                int G25 = com.bumptech.glide.e.G(l2, "minimum_retention_duration");
                int G26 = com.bumptech.glide.e.G(l2, "schedule_requested_at");
                int G27 = com.bumptech.glide.e.G(l2, "run_in_foreground");
                int G28 = com.bumptech.glide.e.G(l2, "out_of_quota_policy");
                int i7 = G17;
                ArrayList arrayList = new ArrayList(l2.getCount());
                while (l2.moveToNext()) {
                    String string = l2.getString(G12);
                    int i8 = G12;
                    String string2 = l2.getString(G14);
                    int i9 = G14;
                    c cVar = new c();
                    int i10 = G4;
                    cVar.f1752a = com.bumptech.glide.d.A(l2.getInt(G4));
                    if (l2.getInt(G5) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    cVar.f1753b = z5;
                    if (l2.getInt(G6) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    cVar.f1754c = z6;
                    if (l2.getInt(G7) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    cVar.f1755d = z7;
                    if (l2.getInt(G8) != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    cVar.e = z8;
                    int i11 = G5;
                    int i12 = G6;
                    cVar.f1756f = l2.getLong(G9);
                    cVar.g = l2.getLong(G10);
                    cVar.f1757h = com.bumptech.glide.d.e(l2.getBlob(G11));
                    i iVar = new i(string, string2);
                    iVar.f2677b = com.bumptech.glide.d.C(l2.getInt(G13));
                    iVar.f2679d = l2.getString(G15);
                    iVar.e = J0.g.a(l2.getBlob(G16));
                    int i13 = i7;
                    iVar.f2680f = J0.g.a(l2.getBlob(i13));
                    int i14 = G15;
                    int i15 = G18;
                    iVar.g = l2.getLong(i15);
                    int i16 = G19;
                    int i17 = G13;
                    iVar.f2681h = l2.getLong(i16);
                    int i18 = G7;
                    int i19 = G20;
                    iVar.f2682i = l2.getLong(i19);
                    int i20 = G21;
                    iVar.f2684k = l2.getInt(i20);
                    int i21 = G22;
                    int i22 = G16;
                    iVar.f2685l = com.bumptech.glide.d.z(l2.getInt(i21));
                    int i23 = G23;
                    iVar.f2686m = l2.getLong(i23);
                    int i24 = G24;
                    iVar.f2687n = l2.getLong(i24);
                    int i25 = G25;
                    iVar.f2688o = l2.getLong(i25);
                    int i26 = G26;
                    iVar.f2689p = l2.getLong(i26);
                    int i27 = G27;
                    if (l2.getInt(i27) != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    iVar.f2690q = z9;
                    int i28 = G28;
                    iVar.f2691r = com.bumptech.glide.d.B(l2.getInt(i28));
                    iVar.f2683j = cVar;
                    arrayList.add(iVar);
                    G21 = i20;
                    G13 = i17;
                    G19 = i16;
                    G24 = i24;
                    G7 = i18;
                    i7 = i13;
                    G27 = i27;
                    G5 = i11;
                    G18 = i15;
                    G16 = i22;
                    G20 = i19;
                    G22 = i21;
                    G25 = i25;
                    G23 = i23;
                    G14 = i9;
                    G4 = i10;
                    G28 = i28;
                    G26 = i26;
                    G15 = i14;
                    G12 = i8;
                    G6 = i12;
                }
                l2.close();
                nVar.j();
                ArrayList c6 = t5.c();
                ArrayList a6 = t5.a();
                if (!arrayList.isEmpty()) {
                    i6 = 0;
                    n.c().d(new Throwable[0]);
                    n c7 = n.c();
                    eVar = q5;
                    hVar = r5;
                    gVar = u4;
                    a(hVar, gVar, eVar, arrayList);
                    c7.d(new Throwable[0]);
                } else {
                    eVar = q5;
                    hVar = r5;
                    gVar = u4;
                    i6 = 0;
                }
                if (!c6.isEmpty()) {
                    n.c().d(new Throwable[i6]);
                    n c8 = n.c();
                    a(hVar, gVar, eVar, c6);
                    c8.d(new Throwable[i6]);
                }
                if (!a6.isEmpty()) {
                    n.c().d(new Throwable[i6]);
                    n c9 = n.c();
                    a(hVar, gVar, eVar, a6);
                    c9.d(new Throwable[i6]);
                }
                return new l(J0.g.f1762b);
            } catch (Throwable th) {
                th = th;
                l2.close();
                nVar.j();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            nVar = g;
        }
    }
}
