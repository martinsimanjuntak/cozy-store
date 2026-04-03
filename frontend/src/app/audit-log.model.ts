export interface AuditLog {
  id: number;
  actionType: string;
  actor: string;
  entityName: string;
  entityId: number;
  details: string;
  createdAt: string;
}
