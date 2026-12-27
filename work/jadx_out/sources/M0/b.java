package M0;

import android.content.ClipData;
import android.content.pm.ApkChecksum;
import android.content.res.Configuration;
import android.media.metrics.MediaMetricsManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ void A(ContentInfo.Builder builder, Uri uri) {
        builder.setLinkUri(uri);
    }

    public static /* bridge */ /* synthetic */ void B(ContentInfo.Builder builder, Bundle bundle) {
        builder.setExtras(bundle);
    }

    public static /* bridge */ /* synthetic */ int b(Configuration configuration) {
        return configuration.fontWeightAdjustment;
    }

    public static /* bridge */ /* synthetic */ ApkChecksum e(Object obj) {
        return (ApkChecksum) obj;
    }

    public static /* bridge */ /* synthetic */ MediaMetricsManager h(Object obj) {
        return (MediaMetricsManager) obj;
    }

    public static /* synthetic */ ContentInfo.Builder q(ClipData clipData, int i6) {
        return new ContentInfo.Builder(clipData, i6);
    }

    public static /* bridge */ /* synthetic */ ContentInfo r(ContentInfo.Builder builder) {
        return builder.build();
    }

    public static /* bridge */ /* synthetic */ ContentInfo s(Object obj) {
        return (ContentInfo) obj;
    }

    public static /* bridge */ /* synthetic */ void z(ContentInfo.Builder builder, int i6) {
        builder.setFlags(i6);
    }
}
