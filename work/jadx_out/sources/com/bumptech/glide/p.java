package com.bumptech.glide;

import q1.C2023b;
import q1.InterfaceC2025d;

/* loaded from: classes.dex */
public abstract class p implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC2025d f6903k = C2023b.f23472l;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p clone() {
        try {
            return (p) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return s1.m.b(this.f6903k, ((p) obj).f6903k);
        }
        return false;
    }

    public int hashCode() {
        InterfaceC2025d interfaceC2025d = this.f6903k;
        if (interfaceC2025d != null) {
            return interfaceC2025d.hashCode();
        }
        return 0;
    }
}
