package com.luutinhit.launcher6.compat;

import android.os.Process;
import android.os.UserHandle;
import com.luutinhit.launcher6.f3;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final UserHandle f17880a;

    public q(UserHandle userHandle) {
        this.f17880a = userHandle;
    }

    public static q a(UserHandle userHandle) {
        if (userHandle == null) {
            return null;
        }
        return new q(userHandle);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.luutinhit.launcher6.compat.q, java.lang.Object] */
    public static q b() {
        if (f3.f18260m) {
            return new q(Process.myUserHandle());
        }
        return new Object();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        if (f3.f18260m) {
            return this.f17880a.equals(((q) obj).f17880a);
        }
        return true;
    }

    public final int hashCode() {
        if (f3.f18260m) {
            return this.f17880a.hashCode();
        }
        return 0;
    }

    public final String toString() {
        if (f3.f18260m) {
            return this.f17880a.toString();
        }
        return "";
    }
}
