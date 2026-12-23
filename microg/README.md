# microG upstream build

This directory contains the build integration for the official microG GmsCore source.
The source is checked out from https://github.com/microg/GmsCore during GitHub Actions;
it is not copied, modified, or represented as original Roman GMS Bridge code.

## Build

Run the **Build microG Huawei variant** workflow from the Actions tab. It builds the
upstream `play-services-core` Huawei product flavor with the VTM maps flavor and
publishes the APK, upstream commit ID, and Apache-2.0 license as a workflow artifact.

## Important compatibility note

The Huawei flavor is a build target, not a way to add missing system capabilities.
microG still depends on OS-level signature spoofing or Huawei's supported differentiated
signature mechanism. Building this APK does not prove that a particular EMUI build
supports that mechanism, and it does not make stock EMUI grant it. Do not install this
build over an existing microG installation or remove GBox/microG as an experiment.
First verify compatibility and package/signature behavior on the target firmware.

Upstream project and license remain authoritative:
- Source: https://github.com/microg/GmsCore
- License: Apache License 2.0
