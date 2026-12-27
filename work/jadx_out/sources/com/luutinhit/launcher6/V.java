package com.luutinhit.launcher6;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import java.net.URISyntaxException;
import java.util.List;

/* loaded from: classes.dex */
public final class V extends C1578h {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z f17381c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Z z5) {
        super(z5, 0);
        this.f17381c = z5;
    }

    @Override // com.luutinhit.launcher6.C1578h
    public final long b(XmlResourceParser xmlResourceParser) {
        String e = C1594l.e(xmlResourceParser, "uri");
        if (!TextUtils.isEmpty(e)) {
            try {
                Intent parseUri = Intent.parseUri(e, 0);
                Z z5 = this.f17381c;
                ResolveInfo resolveActivity = z5.f18426b.resolveActivity(parseUri, 65536);
                PackageManager packageManager = z5.f18426b;
                List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(parseUri, 65536);
                int i6 = 0;
                while (true) {
                    if (i6 < queryIntentActivities.size()) {
                        ResolveInfo resolveInfo = queryIntentActivities.get(i6);
                        if (resolveInfo.activityInfo.name.equals(resolveActivity.activityInfo.name) && resolveInfo.activityInfo.packageName.equals(resolveActivity.activityInfo.packageName)) {
                            break;
                        }
                        i6++;
                    } else {
                        int size = queryIntentActivities.size();
                        ResolveInfo resolveInfo2 = null;
                        for (int i7 = 0; i7 < size; i7++) {
                            if ((packageManager.getApplicationInfo(queryIntentActivities.get(i7).activityInfo.packageName, 0).flags & 1) != 0) {
                                if (resolveInfo2 != null) {
                                    resolveActivity = null;
                                    break;
                                }
                                resolveInfo2 = queryIntentActivities.get(i7);
                            }
                        }
                        resolveActivity = resolveInfo2;
                        if (resolveActivity == null) {
                            parseUri.toString();
                            return -1L;
                        }
                    }
                }
                ActivityInfo activityInfo = resolveActivity.activityInfo;
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(activityInfo.packageName);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(270532608);
                    return z5.a(activityInfo.loadLabel(packageManager).toString(), launchIntentForPackage, 0);
                }
            } catch (URISyntaxException unused) {
            }
        }
        return -1L;
    }
}
