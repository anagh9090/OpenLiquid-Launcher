package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.i9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0770i9 implements InterfaceC1542zt {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12460a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12461b;

    public /* synthetic */ C0770i9(String str, int i6) {
        this.f12460a = i6;
        this.f12461b = str;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
    public final Object a(Object obj) {
        String str = this.f12461b;
        switch (this.f12460a) {
            case 0:
                String str2 = (String) obj;
                C0726h9 c0726h9 = AbstractC0900l9.f12892a;
                if (str2 != null) {
                    if (((Boolean) U7.f10385f.t()).booleanValue()) {
                        String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                        String host = Uri.parse(str).getHost();
                        for (int i6 = 0; i6 < 3; i6++) {
                            if (!host.endsWith(strArr[i6])) {
                            }
                        }
                        return str;
                    }
                    String str3 = (String) U7.f10381a.t();
                    String str4 = (String) U7.f10382b.t();
                    if (!TextUtils.isEmpty(str3)) {
                        str = str.replace(str3, str2);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        Uri parse = Uri.parse(str);
                        if (TextUtils.isEmpty(parse.getQueryParameter(str4))) {
                            return parse.buildUpon().appendQueryParameter(str4, str2).toString();
                        }
                        return str;
                    }
                    return str;
                }
                return str;
            case 1:
                Throwable th = (Throwable) obj;
                C0726h9 c0726h92 = AbstractC0900l9.f12892a;
                if (((Boolean) U7.f10387i.t()).booleanValue()) {
                    A1.r.f67A.g.i("prepareClickUrl.attestation2", th);
                }
                return str;
            case 2:
                return new C0962mk(str, (BinderC1031o8) obj);
            default:
                E1.k.e("Error calling adapter: ".concat(String.valueOf(str)));
                String concat = "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str));
                A1.r.f67A.g.i(concat, (Throwable) obj);
                return null;
        }
    }
}
