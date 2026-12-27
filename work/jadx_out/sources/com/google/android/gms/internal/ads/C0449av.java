package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.av, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0449av implements FilenameFilter {

    /* renamed from: a, reason: collision with root package name */
    public final Pattern f11370a;

    public C0449av(Pattern pattern) {
        pattern.getClass();
        this.f11370a = pattern;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return this.f11370a.matcher(str).matches();
    }
}
