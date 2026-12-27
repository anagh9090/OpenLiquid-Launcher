package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.o2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1025o2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f13331a = Pattern.compile("\\{([^}]*)\\}");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f13332b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f13333c;

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f13334d;

    static {
        Locale locale = Locale.US;
        f13332b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f13333c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        f13334d = Pattern.compile("\\\\an(\\d+)");
    }
}
