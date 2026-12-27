package com.luutinhit.launcher6.compat;

import android.content.Context;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f17881a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static r f17882b;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.luutinhit.launcher6.compat.r, java.lang.Object] */
    public static r e(Context context) {
        r rVar;
        synchronized (f17881a) {
            try {
                if (f17882b == null) {
                    if (f3.f18254f) {
                        f17882b = new t(context.getApplicationContext());
                    } else if (f3.f18258k) {
                        f17882b = new t(context.getApplicationContext());
                    } else if (f3.f18260m) {
                        f17882b = new s(context.getApplicationContext());
                    } else {
                        f17882b = new Object();
                    }
                }
                rVar = f17882b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    public void a() {
    }

    public CharSequence b(CharSequence charSequence, q qVar) {
        return charSequence;
    }

    public int c(String str) {
        int indexOf;
        if (str.isEmpty() || (indexOf = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-".indexOf(str.substring(0, 1).toUpperCase())) == -1) {
            return 36;
        }
        return indexOf;
    }

    public String d(int i6) {
        return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-".substring(i6, i6 + 1);
    }

    public long f(q qVar) {
        return 0L;
    }

    public long g(q qVar) {
        return 0L;
    }

    public q h(long j6) {
        return q.b();
    }

    public List i() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(q.b());
        return arrayList;
    }

    public boolean j(q qVar) {
        return false;
    }
}
