package com.luutinhit.launcher6.compat;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes.dex */
public final class a extends r {

    /* renamed from: c, reason: collision with root package name */
    public final Object f17855c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f17856d;
    public final Method e;

    public a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        Class<?> cls = Class.forName("libcore.icu.AlphabeticIndex");
        this.f17856d = cls.getDeclaredMethod("getBucketIndex", String.class);
        this.e = cls.getDeclaredMethod("getBucketLabel", Integer.TYPE);
        Object newInstance = cls.getConstructor(Locale.class).newInstance(locale);
        this.f17855c = newInstance;
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        if (!language.equals(locale2.getLanguage())) {
            cls.getDeclaredMethod("addLabels", Locale.class).invoke(newInstance, locale2);
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final int c(String str) {
        try {
            return ((Integer) this.f17856d.invoke(this.f17855c, str)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return super.c(str);
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final String d(int i6) {
        try {
            return (String) this.e.invoke(this.f17855c, Integer.valueOf(i6));
        } catch (Exception e) {
            e.printStackTrace();
            return super.d(i6);
        }
    }
}
