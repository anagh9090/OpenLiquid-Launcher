package com.luutinhit.launcher6;

import android.content.Intent;
import android.content.res.XmlResourceParser;
import java.net.URISyntaxException;

/* loaded from: classes.dex */
public final class Y extends C1582i {
    @Override // com.luutinhit.launcher6.C1582i
    public final Intent b(XmlResourceParser xmlResourceParser) {
        try {
            return Intent.parseUri(C1594l.e(xmlResourceParser, "uri"), 0);
        } catch (URISyntaxException unused) {
            return null;
        }
    }
}
