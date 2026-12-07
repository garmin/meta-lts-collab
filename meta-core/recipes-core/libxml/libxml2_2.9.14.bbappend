FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

SRC_URI:append = " \
    file://CVE-2026-6653.patch \
    file://CVE-2026-86137.patch \
    file://CVE-2026-86138.patch \
    file://CVE-2026-86140.patch \
    file://CVE-2026-86141.patch \
    file://CVE-2026-86142.patch \
    file://CVE-2026-86143.patch \
    file://CVE-2026-86144.patch \
"

# The Kirkstone source already contains the equivalent zero-length
# guard required for the xmlURIEscapeStr integer-overflow issue.
# https://github.com/GNOME/libxml2/blob/v2.9.14/uri.c#L1689-L1690
# fixed-version: xmlURIEscapeStr returns NULL when xmlStrlen returns zero
CVE_CHECK_IGNORE += "CVE-2026-86139"
