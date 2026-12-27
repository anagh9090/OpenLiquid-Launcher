package com.luutinhit.launcher6;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class Q extends Z {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ CommonAppTypeParser f17302o;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Q(CommonAppTypeParser commonAppTypeParser) {
        super(r1, null, commonAppTypeParser, r1.getResources(), commonAppTypeParser.mResId, "resolve");
        this.f17302o = commonAppTypeParser;
        Context context = commonAppTypeParser.mContext;
    }

    @Override // com.luutinhit.launcher6.C1594l
    public final long a(String str, Intent intent, int i6) {
        if (i6 == 0) {
            CommonAppTypeParser commonAppTypeParser = this.f17302o;
            commonAppTypeParser.parsedIntent = intent;
            commonAppTypeParser.parsedTitle = str;
        }
        return super.a(str, intent, i6);
    }
}
