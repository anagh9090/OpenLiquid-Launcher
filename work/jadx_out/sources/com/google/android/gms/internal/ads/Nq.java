package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes.dex */
public final class Nq {

    /* renamed from: a, reason: collision with root package name */
    public final Pattern f9502a;

    public Nq() {
        Pattern pattern;
        try {
            pattern = Pattern.compile((String) B1.r.f441d.f444c.a(AbstractC1293u7.i6));
        } catch (PatternSyntaxException unused) {
            pattern = null;
        }
        this.f9502a = pattern;
    }
}
