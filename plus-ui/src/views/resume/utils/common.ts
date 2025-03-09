function S4() {
  return (((1 + Math.random()) * 0x10000) | 0).toString(16).substring(1);
}
function geiId() {
  return S4() + S4() + '' + S4() + '' + S4() + '' + S4() + '' + S4() + S4() + S4();
}
export function genId() {
  return geiId();
}

export function setInfoId(basicInfo: any) {
  basicInfo.eduExperienceList?.forEach((item) => {
    if (!item.uid) {
      item.uid = genId();
    }
  });

  basicInfo.workExperienceList?.forEach((item) => {
    if (!item.uid) {
      item.uid = genId();
    }
  });

  basicInfo.clinicalExperienceList?.forEach((item) => {
    if (!item.uid) {
      item.uid = genId();
    }
  });

  basicInfo.awardList?.forEach((item) => {
    if (!item.uid) {
      item.uid = genId();
    }
  });

  basicInfo.gcpList?.forEach((item) => {
    if (!item.uid) {
      item.uid = genId();
    }
  });

  basicInfo.academicPositionList?.forEach((item) => {
    if (!item.uid) {
      item.uid = genId();
    }
  });
}
