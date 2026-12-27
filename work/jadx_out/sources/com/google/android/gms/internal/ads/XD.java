package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes.dex */
public final class XD extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f10922a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f10923b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0363Sb f10924c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XD(C0363Sb c0363Sb, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f10924c = c0363Sb;
        this.f10922a = contentResolver;
        this.f10923b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        C0363Sb c0363Sb = this.f10924c;
        c0363Sb.j(UD.b(c0363Sb.f10128k, (C0946mB) c0363Sb.f10136s, (YD) c0363Sb.f10135r));
    }
}
