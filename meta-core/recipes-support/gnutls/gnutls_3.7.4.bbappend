FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

SRC_URI += "\
    file://CVE-2026-42010.patch \
    file://CVE-2026-33845.patch \
"

