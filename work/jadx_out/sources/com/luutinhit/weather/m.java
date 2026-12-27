package com.luutinhit.weather;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f20893a;

    /* renamed from: b, reason: collision with root package name */
    public Locale f20894b = Locale.getDefault();

    /* renamed from: c, reason: collision with root package name */
    public SimpleDateFormat f20895c;

    public m(String str) {
        this.f20893a = str;
        this.f20895c = new SimpleDateFormat(str, this.f20894b);
    }

    public final String a(long j6) {
        Locale locale = Locale.getDefault();
        if (!locale.equals(this.f20894b)) {
            this.f20894b = locale;
            this.f20895c = new SimpleDateFormat(this.f20893a, locale);
        }
        return this.f20895c.format(Long.valueOf(j6));
    }
}
