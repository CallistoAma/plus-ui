
export interface PaperDataVO {
  id: number;
  unit: string;
  departmentCenter: string;
  paperTitle: string;
  journalName: string;
  journalType: string; // 出版类型（期刊、会议论文）
  isTopJournal: boolean;
  jcrCategory: string; // Assuming jcrCategory can be null if not categorized
  impactFactor: string; // Assuming impactFactor is represented as string for precise values
  documentType: string;
  isGraduatePublished: boolean;
  isFirstUnitXmu: boolean;
  isFirstUnitXmuMedical: boolean;
  firstUnitInternalCorrespondingCount: number;
  isXmuOnlyCorrespondingUnit: boolean;
  isInternationalCollaboration: boolean;
  firstAuthors: string;
  firstAuthorsUnits: string;
  correspondingAuthors: string;
  correspondingAuthorsUnits: string;
  allAuthors: string;
  publicationYear: string;
  publicationMonth: string;
  volume: string;
  issue: string;
  startPage: string;
  endPage: string;
  doi: string;
  wos: string;
  issn: string;
  claimState: number;
  remarks: string;
  status: string;
}

export interface PaperForm extends BaseEntity {
  id?: number;
  unit?: string;
  departmentCenter?: string;
  paperTitle?: string;
  journalName?: string;
  journalType?: string;
  isTopJournal?: boolean;
  jcrCategory?: string;
  impactFactor?: string;
  documentType?: string;
  isGraduatePublished?: boolean;
  isFirstUnitXmu?: boolean;
  isFirstUnitXmuMedical?: boolean;
  firstUnitInternalCorrespondingCount?: number;
  isXmuOnlyCorrespondingUnit?: boolean;
  isInternationalCollaboration?: boolean;
  firstAuthors?: string;
  firstAuthorsUnits?: string;
  correspondingAuthors?: string;
  correspondingAuthorsUnits?: string;
  allAuthors?: string;
  publicationYear?: string;
  publicationMonth?: string;
  volume?: string;
  issue?: string;
  startPage?: string;
  endPage?: string;
  doi?: string;
  wos?: string;
  issn?: string;
  claimState?: number;
  remarks?: string;
  status: string;
  paperId:number;
  authorsList: string;
  authorList:[];
}
