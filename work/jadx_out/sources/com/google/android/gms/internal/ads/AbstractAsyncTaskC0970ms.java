package com.google.android.gms.internal.ads;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.google.android.gms.internal.ads.ms, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractAsyncTaskC0970ms extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public Qq f13171a;

    /* renamed from: b, reason: collision with root package name */
    public final C1049oj f13172b;

    public AbstractAsyncTaskC0970ms(C1049oj c1049oj) {
        this.f13172b = c1049oj;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        Qq qq = this.f13171a;
        if (qq != null) {
            qq.f9902n = null;
            AbstractAsyncTaskC0970ms abstractAsyncTaskC0970ms = (AbstractAsyncTaskC0970ms) ((ArrayDeque) qq.f9901m).poll();
            qq.f9902n = abstractAsyncTaskC0970ms;
            if (abstractAsyncTaskC0970ms != null) {
                abstractAsyncTaskC0970ms.executeOnExecutor((ThreadPoolExecutor) qq.f9900l, new Object[0]);
            }
        }
    }
}
