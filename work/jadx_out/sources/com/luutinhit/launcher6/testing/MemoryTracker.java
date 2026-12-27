package com.luutinhit.launcher6.testing;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.LongSparseArray;
import androidx.appcompat.app.e;
import java.util.ArrayList;
import java.util.Objects;
import v3.b;

/* loaded from: classes.dex */
public class MemoryTracker extends Service {

    /* renamed from: p, reason: collision with root package name */
    public ActivityManager f19150p;

    /* renamed from: k, reason: collision with root package name */
    public final LongSparseArray f19145k = new LongSparseArray();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f19146l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public int[] f19147m = new int[0];

    /* renamed from: n, reason: collision with root package name */
    public final Object f19148n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public final e f19149o = new e(this);

    /* renamed from: q, reason: collision with root package name */
    public final b f19151q = new b(this);

    /* JADX WARN: Type inference failed for: r3v3, types: [v3.c, java.lang.Object] */
    public final void a(int i6, long j6) {
        synchronized (this.f19148n) {
            long j7 = i6;
            try {
                Long valueOf = Long.valueOf(j7);
                if (this.f19146l.contains(valueOf)) {
                    return;
                }
                this.f19146l.add(valueOf);
                b();
                LongSparseArray longSparseArray = this.f19145k;
                ?? obj = new Object();
                obj.f24390d = new long[256];
                obj.e = new long[256];
                obj.f24391f = 1L;
                obj.g = 0;
                obj.f24387a = j6;
                longSparseArray.put(j7, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        ArrayList arrayList = this.f19146l;
        int size = arrayList.size();
        this.f19147m = new int[size];
        StringBuffer stringBuffer = new StringBuffer("Now tracking processes: ");
        for (int i6 = 0; i6 < size; i6++) {
            int intValue = ((Long) arrayList.get(i6)).intValue();
            this.f19147m[i6] = intValue;
            stringBuffer.append(intValue);
            stringBuffer.append(" ");
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.f19149o.sendEmptyMessage(1);
        return this.f19151q;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        this.f19150p = activityManager;
        for (ActivityManager.RunningServiceInfo runningServiceInfo : activityManager.getRunningServices(256)) {
            if (runningServiceInfo.service.getPackageName().equals(getPackageName())) {
                a(runningServiceInfo.pid, System.currentTimeMillis() - (SystemClock.elapsedRealtime() - runningServiceInfo.activeSince));
            }
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : this.f19150p.getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.startsWith(getPackageName())) {
                a(runningAppProcessInfo.pid, System.currentTimeMillis());
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f19149o.sendEmptyMessage(2);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        Objects.toString(intent);
        if (intent != null && "com.luutinhit.launcher6.action.START_TRACKING".equals(intent.getAction())) {
            int intExtra = intent.getIntExtra("pid", -1);
            intent.getStringExtra("name");
            a(intExtra, intent.getLongExtra("start", System.currentTimeMillis()));
        }
        this.f19149o.sendEmptyMessage(1);
        return 1;
    }
}
