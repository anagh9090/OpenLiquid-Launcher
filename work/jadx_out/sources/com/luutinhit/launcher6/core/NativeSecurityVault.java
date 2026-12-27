package com.luutinhit.launcher6.core;

/* loaded from: classes.dex */
public abstract class NativeSecurityVault {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f17965a;

    static {
        try {
            System.loadLibrary("renderscript-toolkit");
            f17965a = true;
        } catch (Throwable unused) {
            f17965a = false;
        }
    }

    public static native String nativeGetBtnCopyLabel();

    public static native String nativeGetBtnSendLabel();

    public static native String nativeGetDeveloperClaimReport(Object obj);

    public static native String nativeGetDeveloperEmail();

    public static native String nativeGetDialogTitle();

    public static native String nativeGetEmailSubject();

    public static native String nativeGetToastCopiedMsg();

    public static native boolean nativeInitSecurity(Object obj);
}
