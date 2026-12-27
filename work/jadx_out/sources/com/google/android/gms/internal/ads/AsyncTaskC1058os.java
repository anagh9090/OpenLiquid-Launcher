package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.os, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AsyncTaskC1058os extends AbstractAsyncTaskC0970ms {

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f13472c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONObject f13473d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13474f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncTaskC1058os(C1049oj c1049oj, HashSet hashSet, JSONObject jSONObject, long j6, int i6) {
        super(c1049oj);
        this.f13474f = i6;
        this.f13472c = new HashSet(hashSet);
        this.f13473d = jSONObject;
        this.e = j6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractAsyncTaskC0970ms
    /* renamed from: a */
    public final void onPostExecute(String str) {
        Xr xr;
        switch (this.f13474f) {
            case 0:
                b(str);
                super.onPostExecute(str);
                return;
            default:
                if (!TextUtils.isEmpty(str) && (xr = Xr.f10972c) != null) {
                    for (Pr pr : Collections.unmodifiableCollection(xr.f10973a)) {
                        if (this.f13472c.contains(pr.g)) {
                            AbstractC0664fs abstractC0664fs = pr.f9789d;
                            if (this.e >= abstractC0664fs.f12189c) {
                                abstractC0664fs.f12190d = 2;
                                K.v(abstractC0664fs.a(), "setNativeViewHierarchy", str, abstractC0664fs.f12187a);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                return;
        }
    }

    public void b(String str) {
        Xr xr = Xr.f10972c;
        if (xr != null) {
            for (Pr pr : Collections.unmodifiableCollection(xr.f10973a)) {
                if (this.f13472c.contains(pr.g)) {
                    AbstractC0664fs abstractC0664fs = pr.f9789d;
                    if (this.e >= abstractC0664fs.f12189c && abstractC0664fs.f12190d != 3) {
                        abstractC0664fs.f12190d = 3;
                        K.v(abstractC0664fs.a(), "setNativeViewHierarchy", str, abstractC0664fs.f12187a);
                    }
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f13474f) {
            case 0:
                return this.f13473d.toString();
            default:
                C1049oj c1049oj = this.f13172b;
                JSONObject jSONObject = (JSONObject) c1049oj.f13419l;
                JSONObject jSONObject2 = this.f13473d;
                if (AbstractC0838js.e(jSONObject2, jSONObject)) {
                    return null;
                }
                c1049oj.f13419l = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractAsyncTaskC0970ms, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f13474f) {
            case 0:
                String str = (String) obj;
                b(str);
                super.onPostExecute(str);
                return;
            default:
                onPostExecute((String) obj);
                return;
        }
    }
}
