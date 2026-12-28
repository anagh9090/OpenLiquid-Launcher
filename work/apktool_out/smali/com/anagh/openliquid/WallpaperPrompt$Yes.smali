.class public final Lcom/anagh/openliquid/WallpaperPrompt$Yes;
.super Ljava/lang/Object;
.implements Landroid/content/DialogInterface$OnClickListener;
.source "WallpaperPrompt.java"


# instance fields
.field final synthetic a:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/anagh/openliquid/WallpaperPrompt$Yes;->a:Landroid/app/Activity;

    .line 3
    return-void
.end method


.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/WallpaperPrompt$Yes;->a:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 4
    .line 5
    move-result-object v1

    .line 6
    const-string v2, "wallpaper.jpg"

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 9
    .line 10
    move-result-object v3

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    .line 16
    invoke-static {v3, v4, v5}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    move-result-object v6

    .line 19
    .line 20
    if-nez v6, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    .line 24
    :cond_0
    .line 25
    .line 26
    invoke-static {v0}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 27
    .line 28
    move-result-object v7

    .line 29
    .line 30
    invoke-virtual {v7, v6}, Landroid/app/WallpaperManager;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 31
    .line 32
    return-void
.end method
