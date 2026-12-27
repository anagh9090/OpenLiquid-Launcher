package com.google.android.gms.ads.internal.util;

import android.os.SystemClock;
import com.google.android.gms.internal.ads.InterfaceC1201s3;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class x implements InterfaceC1201s3 {

    /* renamed from: k, reason: collision with root package name */
    public long f7071k;

    /* renamed from: l, reason: collision with root package name */
    public long f7072l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f7073m;

    public x(int i6, long j6) {
        switch (i6) {
            case 2:
                this.f7073m = new LinkedHashMap(100, 0.75f, true);
                this.f7071k = j6;
                return;
            default:
                this.f7072l = Long.MIN_VALUE;
                this.f7073m = new Object();
                this.f7071k = j6;
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1201s3
    public void a(MessageDigest[] messageDigestArr, long j6, int i6) {
        MappedByteBuffer map = ((FileChannel) this.f7073m).map(FileChannel.MapMode.READ_ONLY, this.f7071k + j6, i6);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1201s3
    public long b() {
        return this.f7072l;
    }

    public synchronized Object c(Object obj) {
        Object obj2;
        s1.i iVar = (s1.i) ((LinkedHashMap) this.f7073m).get(obj);
        if (iVar != null) {
            obj2 = iVar.f23987a;
        } else {
            obj2 = null;
        }
        return obj2;
    }

    public int d(Object obj) {
        return 1;
    }

    public synchronized Object f(Object obj, Object obj2) {
        s1.i iVar;
        int d6 = d(obj2);
        long j6 = d6;
        Object obj3 = null;
        if (j6 >= this.f7071k) {
            e(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f7072l += j6;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f7073m;
        if (obj2 == null) {
            iVar = null;
        } else {
            iVar = new s1.i(d6, obj2);
        }
        s1.i iVar2 = (s1.i) linkedHashMap.put(obj, iVar);
        if (iVar2 != null) {
            this.f7072l -= iVar2.f23988b;
            if (!iVar2.f23987a.equals(obj2)) {
                e(obj, iVar2.f23987a);
            }
        }
        g(this.f7071k);
        if (iVar2 != null) {
            obj3 = iVar2.f23987a;
        }
        return obj3;
    }

    public synchronized void g(long j6) {
        while (this.f7072l > j6) {
            Iterator it = ((LinkedHashMap) this.f7073m).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            s1.i iVar = (s1.i) entry.getValue();
            this.f7072l -= iVar.f23988b;
            Object key = entry.getKey();
            it.remove();
            e(key, iVar.f23987a);
        }
    }

    public void h(long j6) {
        synchronized (this.f7073m) {
            this.f7071k = j6;
        }
    }

    public boolean i() {
        synchronized (this.f7073m) {
            try {
                A1.r.f67A.f75j.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.f7072l + this.f7071k > elapsedRealtime) {
                    return false;
                }
                this.f7072l = elapsedRealtime;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public x(FileChannel fileChannel, long j6, long j7) {
        this.f7073m = fileChannel;
        this.f7071k = j6;
        this.f7072l = j7;
    }

    public void e(Object obj, Object obj2) {
    }
}
