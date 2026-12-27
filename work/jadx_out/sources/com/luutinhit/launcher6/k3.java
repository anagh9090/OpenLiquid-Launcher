package com.luutinhit.launcher6;

import android.content.ComponentName;
import java.util.Objects;
import w3.C2191m;

/* loaded from: classes.dex */
public final class k3 extends C2191m {

    /* renamed from: d, reason: collision with root package name */
    public final String f18423d;

    public k3(ComponentName componentName, com.luutinhit.launcher6.compat.q qVar, String str) {
        super(componentName, qVar);
        this.f18423d = str;
    }

    @Override // w3.C2191m
    public final boolean equals(Object obj) {
        Objects.toString(obj);
        if (super.equals(obj) && ((k3) obj).f18423d.equals(this.f18423d)) {
            return true;
        }
        return false;
    }

    @Override // w3.C2191m
    public final int hashCode() {
        return this.f18423d.hashCode() ^ this.f24801c;
    }
}
