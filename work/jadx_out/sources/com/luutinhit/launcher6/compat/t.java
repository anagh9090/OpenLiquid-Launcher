package com.luutinhit.launcher6.compat;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.util.LongSparseArray;
import com.luutinhit.launcher6.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class t extends s {

    /* renamed from: f, reason: collision with root package name */
    public final PackageManager f17885f;
    public final Context g;

    public t(Context context) {
        super(context);
        this.f17885f = context.getPackageManager();
        this.g = context;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [w3.Q, android.util.LongSparseArray] */
    @Override // com.luutinhit.launcher6.compat.s, com.luutinhit.launcher6.compat.r
    public final void a() {
        synchronized (this) {
            try {
                this.f17883c = new LongSparseArray();
                this.f17884d = new HashMap();
                List<UserHandle> userProfiles = this.e.getUserProfiles();
                if (userProfiles != null) {
                    for (UserHandle userHandle : userProfiles) {
                        long serialNumberForUser = this.e.getSerialNumberForUser(userHandle);
                        q a6 = q.a(userHandle);
                        this.f17883c.put(serialNumberForUser, a6);
                        this.f17884d.put(a6, Long.valueOf(serialNumberForUser));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final CharSequence b(CharSequence charSequence, q qVar) {
        if (qVar == null) {
            return charSequence;
        }
        return this.f17885f.getUserBadgedLabel(charSequence, qVar.f17880a);
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final long g(q qVar) {
        long userCreationTime;
        try {
            if (f3.f18255h) {
                userCreationTime = this.e.getUserCreationTime(qVar.f17880a);
                return userCreationTime;
            }
            SharedPreferences u4 = f3.u(this.g);
            String str = "user_creation_time_" + f(qVar);
            if (!u4.contains(str)) {
                u4.edit().putLong(str, System.currentTimeMillis()).apply();
            }
            return u4.getLong(str, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final List i() {
        synchronized (this) {
            try {
                if (this.f17883c != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f17884d.keySet());
                    return arrayList;
                }
                List<UserHandle> userProfiles = this.e.getUserProfiles();
                if (userProfiles == null) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList2 = new ArrayList(userProfiles.size());
                Iterator<UserHandle> it = userProfiles.iterator();
                while (it.hasNext()) {
                    arrayList2.add(q.a(it.next()));
                }
                return arrayList2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
