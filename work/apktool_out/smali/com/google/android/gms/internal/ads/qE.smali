.class public final synthetic Lcom/google/android/gms/internal/ads/qE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/AudioRouting$OnRoutingChangedListener;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/ads/rE;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/ads/rE;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/ads/qE;->a:Lcom/google/android/gms/internal/ads/rE;

    return-void
.end method


# virtual methods
.method public final onRoutingChanged(Landroid/media/AudioRouting;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/ads/qE;->a:Lcom/google/android/gms/internal/ads/rE;

    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/rE;->a(Lcom/google/android/gms/internal/ads/rE;Landroid/media/AudioRouting;)V

    return-void
.end method
