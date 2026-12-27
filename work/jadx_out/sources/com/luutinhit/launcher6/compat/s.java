package com.luutinhit.launcher6.compat;

import android.content.Context;
import android.os.UserManager;
import android.util.LongSparseArray;
import java.util.HashMap;
import w3.Q;

/* loaded from: classes.dex */
public class s extends r {

    /* renamed from: c, reason: collision with root package name */
    public Q f17883c;

    /* renamed from: d, reason: collision with root package name */
    public HashMap f17884d;
    public final UserManager e;

    public s(Context context) {
        this.e = (UserManager) context.getSystemService("user");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [w3.Q, android.util.LongSparseArray] */
    @Override // com.luutinhit.launcher6.compat.r
    public void a() {
        synchronized (this) {
            this.f17883c = new LongSparseArray();
            this.f17884d = new HashMap();
            q b2 = q.b();
            long serialNumberForUser = this.e.getSerialNumberForUser(b2.f17880a);
            this.f17883c.put(serialNumberForUser, b2);
            this.f17884d.put(b2, Long.valueOf(serialNumberForUser));
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final long f(q qVar) {
        Long l2;
        if (qVar == null || qVar.f17880a == null) {
            return 0L;
        }
        synchronized (this) {
            try {
                HashMap hashMap = this.f17884d;
                if (hashMap != null && (l2 = (Long) hashMap.get(qVar)) != null) {
                    return l2.longValue();
                }
                long serialNumberForUser = this.e.getSerialNumberForUser(qVar.f17880a);
                if (serialNumberForUser >= 0) {
                    synchronized (this) {
                        try {
                            HashMap hashMap2 = this.f17884d;
                            if (hashMap2 != null) {
                                hashMap2.put(qVar, Long.valueOf(serialNumberForUser));
                            }
                            Q q5 = this.f17883c;
                            if (q5 != null) {
                                q5.put(serialNumberForUser, qVar);
                            }
                        } finally {
                        }
                    }
                    return serialNumberForUser;
                }
                return serialNumberForUser;
            } finally {
            }
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final q h(long j6) {
        q qVar;
        if (j6 < 0) {
            return null;
        }
        synchronized (this) {
            try {
                Q q5 = this.f17883c;
                if (q5 != null && (qVar = (q) q5.get(j6)) != null) {
                    return qVar;
                }
                q a6 = q.a(this.e.getUserForSerialNumber(j6));
                if (a6 != null) {
                    synchronized (this) {
                        try {
                            Q q6 = this.f17883c;
                            if (q6 != null) {
                                q6.put(j6, a6);
                            }
                            HashMap hashMap = this.f17884d;
                            if (hashMap != null) {
                                hashMap.put(a6, Long.valueOf(j6));
                            }
                        } finally {
                        }
                    }
                    return a6;
                }
                return a6;
            } finally {
            }
        }
    }
}
