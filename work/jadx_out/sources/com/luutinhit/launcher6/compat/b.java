package com.luutinhit.launcher6.compat;

import android.content.Context;
import android.content.res.Configuration;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes.dex */
public final class b extends r {

    /* renamed from: c, reason: collision with root package name */
    public final Object f17857c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f17858d;
    public final Method e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f17859f;

    public b(Context context) {
        Locale locale;
        Object invoke = Configuration.class.getDeclaredMethod("getLocales", null).invoke(context.getResources().getConfiguration(), null);
        int intValue = ((Integer) invoke.getClass().getDeclaredMethod("size", null).invoke(invoke, null)).intValue();
        Class<?> cls = invoke.getClass();
        Class<?> cls2 = Integer.TYPE;
        Method declaredMethod = cls.getDeclaredMethod("get", cls2);
        if (intValue == 0) {
            locale = Locale.ENGLISH;
        } else {
            locale = (Locale) declaredMethod.invoke(invoke, 0);
        }
        Class<?> cls3 = Class.forName("android.icu.text.AlphabeticIndex");
        this.f17857c = cls3.getConstructor(Locale.class).newInstance(locale);
        Method declaredMethod2 = cls3.getDeclaredMethod("addLabels", Locale[].class);
        for (int i6 = 1; i6 < intValue; i6++) {
            declaredMethod2.invoke(this.f17857c, new Locale[]{(Locale) declaredMethod.invoke(invoke, Integer.valueOf(i6))});
        }
        declaredMethod2.invoke(this.f17857c, new Locale[]{Locale.ENGLISH});
        Object invoke2 = this.f17857c.getClass().getDeclaredMethod("buildImmutableIndex", null).invoke(this.f17857c, null);
        this.f17857c = invoke2;
        this.f17858d = invoke2.getClass().getDeclaredMethod("getBucketIndex", CharSequence.class);
        Method declaredMethod3 = invoke2.getClass().getDeclaredMethod("getBucket", cls2);
        this.e = declaredMethod3;
        this.f17859f = declaredMethod3.getReturnType().getDeclaredMethod("getLabel", null);
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final int c(String str) {
        try {
            return ((Integer) this.f17858d.invoke(this.f17857c, str)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return super.c(str);
        }
    }

    @Override // com.luutinhit.launcher6.compat.r
    public final String d(int i6) {
        try {
            return (String) this.f17859f.invoke(this.e.invoke(this.f17857c, Integer.valueOf(i6)), null);
        } catch (Exception e) {
            e.printStackTrace();
            return super.d(i6);
        }
    }
}
